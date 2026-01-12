package com.poslic.features.auth.data.repository

import android.util.Log
import com.poslic.core.domain.model.User
import com.poslic.features.auth.data.remote.dto.UserDto
import com.poslic.features.auth.data.remote.dto.UserInsertDto
import com.poslic.features.auth.domain.repository.AuthRepository
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.OtpType
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.status.SessionStatus
import io.github.jan.supabase.postgrest.Postgrest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

/**
 * Implementation of AuthRepository using Supabase Auth and Postgrest.
 */
class AuthRepositoryImpl(
    private val auth: Auth,
    private val postgrest: Postgrest
) : AuthRepository {

    companion object {
        private const val TAG = "AuthRepository"
    }

    override suspend fun getCurrentUser(): User? {
        val session = auth.currentSessionOrNull() ?: return null
        return getUserFromDatabase(session.user?.id ?: return null)
    }

    override fun observeAuthState(): Flow<User?> {
        return auth.sessionStatus.map { status ->
            when (status) {
                is SessionStatus.Authenticated -> {
                    val userId = status.session.user?.id ?: return@map null
                    getUserFromDatabase(userId)
                }
                else -> null
            }
        }
    }

    override suspend fun login(email: String, password: String): User {
        Log.d(TAG, "login: Signing in with email: $email")
        try {
            auth.signInWith(Email) {
                this.email = email
                this.password = password
            }
            Log.d(TAG, "login: Supabase signIn successful")
        } catch (e: Exception) {
            Log.e(TAG, "login: Supabase signIn failed: ${e.message}", e)
            throw e
        }

        val authUser = auth.currentUserOrNull()
        val userId = authUser?.id
        if (userId == null) {
            Log.e(TAG, "login: No user returned after signIn")
            throw Exception("Login failed: No user returned")
        }
        Log.d(TAG, "login: User ID: $userId")

        // Try to get user from database
        var user = getUserFromDatabase(userId)

        // If user doesn't exist in database, create it from auth metadata (first login after email verification)
        if (user == null) {
            Log.d(TAG, "login: User not in database, creating from auth metadata")
            user = createUserFromAuthMetadata(userId, email, authUser.userMetadata)
        }

        if (user == null) {
            Log.e(TAG, "login: Failed to get or create user for ID: $userId")
            throw Exception("User data not found")
        }

        Log.d(TAG, "login: User data retrieved successfully")
        return user
    }

    private suspend fun createUserFromAuthMetadata(
        userId: String,
        email: String,
        metadata: kotlinx.serialization.json.JsonObject?
    ): User? {
        val firstName = metadata?.get("first_name")?.toString()?.trim('"') ?: ""
        val lastName = metadata?.get("last_name")?.toString()?.trim('"') ?: ""
        val displayName = metadata?.get("display_name")?.toString()?.trim('"') ?: "$firstName $lastName".trim()
        val phone = metadata?.get("phone")?.toString()?.trim('"') ?: ""

        Log.d(TAG, "createUserFromAuthMetadata: firstName=$firstName, lastName=$lastName, phone=$phone")

        if (firstName.isEmpty() || lastName.isEmpty()) {
            Log.e(TAG, "createUserFromAuthMetadata: Missing required metadata")
            return null
        }

        val userInsert = UserInsertDto(
            id = userId,
            email = email,
            displayName = displayName,
            firstName = firstName,
            lastName = lastName,
            phone = phone
        )

        try {
            Log.d(TAG, "createUserFromAuthMetadata: Inserting user into database")
            postgrest.from("users").insert(userInsert)
            Log.d(TAG, "createUserFromAuthMetadata: User inserted successfully")
            return getUserFromDatabase(userId)
        } catch (e: Exception) {
            Log.e(TAG, "createUserFromAuthMetadata: Failed to insert user: ${e.message}", e)
            return null
        }
    }

    override suspend fun register(
        email: String,
        password: String,
        firstName: String,
        lastName: String,
        phone: String
    ): User {
        Log.d(TAG, "register: Creating Supabase Auth user for email: $email")

        val displayName = "$firstName $lastName"

        // Create Supabase Auth user with metadata (stored for later use during first login)
        val result = try {
            auth.signUpWith(Email) {
                this.email = email
                this.password = password
                this.data = buildJsonObject {
                    put("first_name", firstName)
                    put("last_name", lastName)
                    put("display_name", displayName)
                    put("phone", phone)
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "register: Supabase signUp failed: ${e.message}", e)
            throw e
        }
        Log.d(TAG, "register: Supabase signUp completed, result id: ${result?.id}")

        // Get user ID from signup result (works even when email confirmation is pending)
        val userId = result?.id
            ?: auth.currentUserOrNull()?.id
        if (userId == null) {
            Log.e(TAG, "register: No user ID returned from signUp or currentUser")
            throw Exception("Registration failed: No user created")
        }
        Log.d(TAG, "register: User ID: $userId")

        // Note: Database record will be created during first login after email verification
        // This avoids RLS issues when there's no active session
        Log.d(TAG, "register: User metadata saved, database record will be created after email verification")

        return User(
            uid = userId,
            email = email,
            displayName = displayName,
            firstName = firstName,
            lastName = lastName,
            phone = phone,
            emailVerified = false
        )
    }

    override suspend fun logout() {
        auth.signOut()
    }

    override suspend fun sendPasswordResetEmail(email: String) {
        auth.resetPasswordForEmail(email)
    }

    override fun isLoggedIn(): Boolean {
        return auth.currentSessionOrNull() != null
    }

    override suspend fun changePassword(currentPassword: String, newPassword: String) {
        val user = auth.currentUserOrNull()
            ?: throw Exception("No user logged in")

        val email = user.email
            ?: throw Exception("User has no email")

        // Re-authenticate with current password
        auth.signInWith(Email) {
            this.email = email
            this.password = currentPassword
        }

        // Update password
        auth.updateUser {
            this.password = newPassword
        }
    }

    override suspend fun sendVerificationEmail(email: String) {
        // Resend verification email using the provided email address
        auth.resendEmail(OtpType.Email.SIGNUP, email)
    }

    override suspend fun isEmailVerified(): Boolean {
        // Refresh the session to get latest user data
        auth.refreshCurrentSession()

        val user = auth.currentUserOrNull() ?: return false
        val isVerified = user.emailConfirmedAt != null

        // Update database if email is now verified
        if (isVerified) {
            val userId = user.id
            postgrest.from("users")
                .update(mapOf("email_verified" to true)) {
                    filter { eq("id", userId) }
                }
        }

        return isVerified
    }

    private suspend fun getUserFromDatabase(userId: String): User? {
        return try {
            val result = postgrest.from("users")
                .select()
                .decodeList<UserDto>()
                .find { it.id == userId }

            result?.toDomain()
        } catch (e: Exception) {
            null
        }
    }
}
