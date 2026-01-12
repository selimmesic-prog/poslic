package com.poslic.features.auth.domain.repository

import com.poslic.core.domain.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for authentication operations.
 * Implementation is in the data layer.
 */
interface AuthRepository {

    /**
     * Get the currently authenticated user, or null if not logged in.
     */
    suspend fun getCurrentUser(): User?

    /**
     * Observe authentication state changes.
     * Emits the current user or null when logged out.
     */
    fun observeAuthState(): Flow<User?>

    /**
     * Sign in with email and password.
     * @return The authenticated user
     * @throws Exception if authentication fails
     */
    suspend fun login(email: String, password: String): User

    /**
     * Register a new user with email and password.
     * Creates both Supabase Auth user and user record.
     * @return The newly created user
     * @throws Exception if registration fails
     */
    suspend fun register(
        email: String,
        password: String,
        firstName: String,
        lastName: String,
        phone: String
    ): User

    /**
     * Sign out the current user.
     */
    suspend fun logout()

    /**
     * Send password reset email.
     */
    suspend fun sendPasswordResetEmail(email: String)

    /**
     * Check if a user is currently logged in.
     */
    fun isLoggedIn(): Boolean

    /**
     * Change the user's password.
     * Requires re-authentication with current password.
     */
    suspend fun changePassword(currentPassword: String, newPassword: String)

    /**
     * Send email verification to the specified email address.
     */
    suspend fun sendVerificationEmail(email: String)

    /**
     * Check if the current user's email is verified.
     * Reloads user data from Supabase to get the latest status.
     * @return true if email is verified, false otherwise
     */
    suspend fun isEmailVerified(): Boolean
}
