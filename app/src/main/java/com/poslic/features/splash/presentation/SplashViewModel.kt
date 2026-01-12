package com.poslic.features.splash.presentation

import android.util.Log
import com.poslic.core.presentation.BaseViewModel
import com.poslic.features.auth.domain.usecase.CheckEmailVerificationUseCase
import com.poslic.features.auth.domain.usecase.GetCurrentUserUseCase
import com.poslic.features.messaging.domain.model.MessageType
import com.poslic.features.messaging.domain.model.OfferStatus
import com.poslic.features.messaging.domain.repository.MessagingRepository
import com.poslic.features.messaging.domain.usecase.AcceptOfferUseCase
import com.poslic.features.splash.presentation.contract.SplashEffect
import com.poslic.features.splash.presentation.contract.SplashIntent
import com.poslic.features.splash.presentation.contract.SplashState
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.status.SessionStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first

class SplashViewModel(
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val checkEmailVerificationUseCase: CheckEmailVerificationUseCase,
    private val messagingRepository: MessagingRepository,
    private val acceptOfferUseCase: AcceptOfferUseCase,
    private val auth: Auth
) : BaseViewModel<SplashState, SplashIntent, SplashEffect>(SplashState()) {

    companion object {
        private const val TAG = "SplashViewModel"
    }

    init {
        onIntent(SplashIntent.CheckAuthState)
    }

    override fun onIntent(intent: SplashIntent) {
        when (intent) {
            is SplashIntent.CheckAuthState -> checkAuthState()
        }
    }

    private fun checkAuthState() {
        launch(
            onError = { error ->
                Log.e(TAG, "Error checking auth state", error)
                // On error, navigate to login
                setEffect { SplashEffect.NavigateToLogin }
            }
        ) {
            setState { copy(isLoading = true) }

            // Wait for session to be loaded from storage
            // Give it a moment to load the persisted session
            Log.d(TAG, "Waiting for session to load from storage...")

            // Wait for session status to settle (not be in initial/loading state)
            var attempts = 0
            var sessionStatus: SessionStatus
            do {
                sessionStatus = auth.sessionStatus.first()
                Log.d(TAG, "Session status attempt $attempts: $sessionStatus")
                if (sessionStatus !is SessionStatus.Authenticated) {
                    delay(100) // Small delay before retry
                }
                attempts++
            } while (sessionStatus !is SessionStatus.Authenticated && attempts < 10)

            Log.d(TAG, "Final session status: $sessionStatus")

            when (sessionStatus) {
                is SessionStatus.Authenticated -> {
                    Log.d(TAG, "User is authenticated, checking email verification")
                    val user = auth.currentUserOrNull()
                    if (user != null) {
                        // Check if email is verified
                        val verificationResult = checkEmailVerificationUseCase()
                        verificationResult.fold(
                            onSuccess = { isVerified ->
                                if (isVerified) {
                                    // Auto-accept any pending offers before navigating to main
                                    autoAcceptPendingOffers()
                                    setEffect { SplashEffect.NavigateToMain }
                                } else {
                                    setEffect { SplashEffect.NavigateToEmailVerification(user.email ?: "") }
                                }
                            },
                            onFailure = {
                                // On verification check failure, navigate to email verification
                                setEffect { SplashEffect.NavigateToEmailVerification(user.email ?: "") }
                            }
                        )
                    } else {
                        setEffect { SplashEffect.NavigateToLogin }
                    }
                }
                else -> {
                    Log.d(TAG, "User is not authenticated, navigating to login")
                    setEffect { SplashEffect.NavigateToLogin }
                }
            }
        }
    }

    private fun autoAcceptPendingOffers() {
        val currentUserId = auth.currentUserOrNull()?.id ?: return

        launch(
            onError = { error ->
                Log.e(TAG, "Failed to auto-accept offers", error)
                // Don't block navigation on error
            }
        ) {
            Log.d(TAG, "Checking for pending offers to auto-accept for user: $currentUserId")

            // Get all conversations for the current user (both active and archived)
            val activeConversations = messagingRepository.getConversations(currentUserId, archived = false, limit = 100).first()
            val archivedConversations = messagingRepository.getConversations(currentUserId, archived = true, limit = 100).first()
            val conversations = activeConversations + archivedConversations
            Log.d(TAG, "Found ${conversations.size} conversations (${activeConversations.size} active, ${archivedConversations.size} archived)")

            for (conversation in conversations) {
                try {
                    // Get messages for this conversation
                    val messages = messagingRepository.getMessages(conversation.id).first()

                    // Find pending offers sent TO the current user (not FROM them)
                    val pendingOffersToMe = messages.filter {
                        it.type == MessageType.OFFER &&
                        it.offerStatus == OfferStatus.PENDING &&
                        it.senderId != currentUserId
                    }

                    for (offer in pendingOffersToMe) {
                        Log.d(TAG, "Auto-accepting offer: ${offer.id} in conversation: ${conversation.id}")

                        // Accept the offer
                        acceptOfferUseCase(
                            AcceptOfferUseCase.Params(
                                messageId = offer.id,
                                conversationId = conversation.id,
                                jobId = conversation.jobId,
                                workerId = currentUserId,
                                offerAmount = offer.offerAmount ?: 0.0
                            )
                        )

                        Log.d(TAG, "Auto-accepted offer: ${offer.id}")
                    }
                } catch (e: Exception) {
                    Log.e(TAG, "Error processing conversation ${conversation.id}", e)
                    // Continue with next conversation
                }
            }

            Log.d(TAG, "Auto-accept process completed")
        }
    }
}
