package com.poslic.features.job_details.presentation

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import com.poslic.R
import io.github.jan.supabase.auth.Auth
import com.poslic.core.presentation.BaseViewModel
import com.poslic.features.job_details.domain.model.Applicant
import com.poslic.features.job_details.domain.usecase.ApplyToJobUseCase
import com.poslic.features.job_details.domain.usecase.CheckApplicationStatusUseCase
import com.poslic.features.job_details.domain.usecase.GetAssignedWorkerUseCase
import com.poslic.features.job_details.domain.usecase.GetJobApplicantsUseCase
import com.poslic.features.job_details.domain.usecase.GetJobDetailsUseCase
import com.poslic.features.create_job.domain.model.JobStatus
import com.poslic.features.my_jobs.domain.model.ApplicationStatus
import com.poslic.features.job_details.presentation.contract.JobDetailsEffect
import com.poslic.features.job_details.presentation.contract.JobDetailsIntent
import com.poslic.features.job_details.presentation.contract.JobDetailsState
import com.poslic.features.job_details.presentation.model.JobDetailsError
import com.poslic.features.job_details.presentation.utils.JobDetailsPresentationConstants
import com.poslic.features.messaging.domain.model.MessageType
import com.poslic.features.messaging.domain.model.OfferStatus
import com.poslic.features.messaging.domain.usecase.AcceptOfferUseCase
import com.poslic.features.messaging.domain.usecase.GetOrCreateConversationUseCase
import com.poslic.features.messaging.domain.usecase.MarkJobAsCompletedUseCase
import com.poslic.features.messaging.domain.usecase.SendOfferUseCase
import com.poslic.features.messaging.domain.repository.MessagingRepository
import kotlinx.coroutines.flow.first

/**
 * ViewModel for Job Details screen.
 */
class JobDetailsViewModel(
    savedStateHandle: SavedStateHandle,
    private val getJobDetailsUseCase: GetJobDetailsUseCase,
    private val applyToJobUseCase: ApplyToJobUseCase,
    private val checkApplicationStatusUseCase: CheckApplicationStatusUseCase,
    private val getJobApplicantsUseCase: GetJobApplicantsUseCase,
    private val getAssignedWorkerUseCase: GetAssignedWorkerUseCase,
    private val getOrCreateConversationUseCase: GetOrCreateConversationUseCase,
    private val markJobAsCompletedUseCase: MarkJobAsCompletedUseCase,
    private val sendOfferUseCase: SendOfferUseCase,
    private val acceptOfferUseCase: AcceptOfferUseCase,
    private val messagingRepository: MessagingRepository,
    private val auth: Auth
) : BaseViewModel<JobDetailsState, JobDetailsIntent, JobDetailsEffect>(JobDetailsState()) {

    private val jobId: String = savedStateHandle.get<String>("jobId")
        ?: throw IllegalArgumentException("jobId is required")

    init {
        loadJobDetails()
    }

    override fun onIntent(intent: JobDetailsIntent) {
        when (intent) {
            is JobDetailsIntent.OnApplyClicked -> handleApply()
            is JobDetailsIntent.OnEmployerClicked -> handleEmployerClick()
            is JobDetailsIntent.OnBackClicked -> setEffect { JobDetailsEffect.NavigateBack }
            is JobDetailsIntent.OnRetry -> loadJobDetails()
            is JobDetailsIntent.OnApplicantClicked -> handleApplicantClick(intent.applicant)
            is JobDetailsIntent.OnAcceptApplicantClicked -> handleAcceptApplicant(intent.applicant)
            is JobDetailsIntent.OnAssignedWorkerClicked -> handleAssignedWorkerClick()
            // Finish job intents
            is JobDetailsIntent.OnShowFinishJobDialog -> setState { copy(showFinishJobDialog = true) }
            is JobDetailsIntent.OnHideFinishJobDialog -> setState { copy(showFinishJobDialog = false) }
            is JobDetailsIntent.OnConfirmFinishJob -> handleFinishJob()
        }
    }

    private fun loadJobDetails() {
        Log.d(JobDetailsPresentationConstants.TAG, JobDetailsPresentationConstants.LOG_LOADING_JOB)
        setState { copy(isLoading = true) }

        launch(
            onError = { error ->
                Log.e(JobDetailsPresentationConstants.TAG, JobDetailsPresentationConstants.LOG_LOAD_FAILED, error)
                setState { copy(isLoading = false) }
                setEffect { JobDetailsEffect.ShowError(JobDetailsError.LoadFailed) }
            }
        ) {
            val jobResult = getJobDetailsUseCase(GetJobDetailsUseCase.Params(jobId))
            val applicationResult = checkApplicationStatusUseCase(CheckApplicationStatusUseCase.Params(jobId))

            jobResult.onSuccess { job ->
                val currentUserId = auth.currentUserOrNull()?.id
                val hasApplied = applicationResult.getOrDefault(false)
                val isOwnJob = job.clientId == currentUserId
                val isAssignedWorker = job.assignedTo == currentUserId

                Log.d(JobDetailsPresentationConstants.TAG, "Job loaded - clientId: ${job.clientId}, currentUserId: $currentUserId, isOwnJob: $isOwnJob, isAssignedWorker: $isAssignedWorker")
                setState {
                    copy(
                        job = job,
                        isLoading = false,
                        hasApplied = hasApplied,
                        isOwnJob = isOwnJob,
                        isAssignedWorker = isAssignedWorker
                    )
                }

                // Load applicants or assigned worker based on job status
                if (isOwnJob) {
                    if (job.status == JobStatus.OPEN) {
                        loadApplicants()
                    } else if (job.assignedTo != null) {
                        loadAssignedWorker(job.assignedTo)
                    }
                }
            }.onFailure { error ->
                Log.e(JobDetailsPresentationConstants.TAG, JobDetailsPresentationConstants.LOG_LOAD_FAILED, error)
                setState { copy(isLoading = false) }
                setEffect { JobDetailsEffect.ShowError(JobDetailsError.LoadFailed) }
            }
        }
    }

    private fun handleApply() {
        if (currentState.hasApplied || currentState.isOwnJob || currentState.isApplying) return

        val job = currentState.job ?: return
        val currentUserId = auth.currentUserOrNull()?.id ?: return

        Log.d(JobDetailsPresentationConstants.TAG, JobDetailsPresentationConstants.LOG_APPLYING)
        setState { copy(isApplying = true) }

        launch(
            onError = { error ->
                Log.e(JobDetailsPresentationConstants.TAG, JobDetailsPresentationConstants.LOG_APPLY_FAILED, error)
                setState { copy(isApplying = false) }
                setEffect { JobDetailsEffect.ShowError(JobDetailsError.ApplyFailed) }
            }
        ) {
            // Step 1: Apply to the job
            val applyResult = applyToJobUseCase(ApplyToJobUseCase.Params(jobId))

            applyResult.onSuccess {
                Log.d(JobDetailsPresentationConstants.TAG, JobDetailsPresentationConstants.LOG_APPLIED)

                // Step 2: Create/get conversation with job owner
                val conversationResult = getOrCreateConversationUseCase(
                    GetOrCreateConversationUseCase.Params(
                        jobId = jobId,
                        jobTitle = job.title,
                        currentUserId = currentUserId,
                        otherUserId = job.clientId,
                        otherUserName = job.clientName,
                        otherUserPhotoUrl = job.clientPhotoUrl
                    )
                )

                conversationResult.onSuccess { conversation ->
                    Log.d(JobDetailsPresentationConstants.TAG, "Conversation created/retrieved: ${conversation.id}")

                    // Step 3: Send offer with job's original price
                    val offerResult = sendOfferUseCase(
                        SendOfferUseCase.Params(
                            conversationId = conversation.id,
                            senderId = currentUserId,
                            amount = job.price.toDouble()
                        )
                    )

                    offerResult.onSuccess {
                        Log.d(JobDetailsPresentationConstants.TAG, "Offer sent successfully with price: ${job.price}")
                    }.onFailure { error ->
                        Log.e(JobDetailsPresentationConstants.TAG, "Failed to send offer", error)
                    }

                    setState { copy(isApplying = false, hasApplied = true) }
                    setEffect { JobDetailsEffect.ShowAppliedMessage(R.string.application_sent) }
                    setEffect { JobDetailsEffect.JobApplied(jobId) }
                }.onFailure { error ->
                    Log.e(JobDetailsPresentationConstants.TAG, "Failed to create conversation", error)
                    // Still mark as applied since the application was successful
                    setState { copy(isApplying = false, hasApplied = true) }
                    setEffect { JobDetailsEffect.ShowAppliedMessage(R.string.application_sent) }
                    setEffect { JobDetailsEffect.JobApplied(jobId) }
                }
            }.onFailure { error ->
                Log.e(JobDetailsPresentationConstants.TAG, JobDetailsPresentationConstants.LOG_APPLY_FAILED, error)
                setState { copy(isApplying = false) }
                setEffect { JobDetailsEffect.ShowError(JobDetailsError.ApplyFailed) }
            }
        }
    }

    private fun handleEmployerClick() {
        currentState.job?.let { job ->
            setEffect { JobDetailsEffect.NavigateToEmployerProfile(job.clientId) }
        }
    }

    private fun loadApplicants() {
        Log.d(JobDetailsPresentationConstants.TAG, "Loading applicants for job: $jobId")
        setState { copy(isLoadingApplicants = true) }

        launch(
            onError = { error ->
                Log.e(JobDetailsPresentationConstants.TAG, "Failed to load applicants", error)
                setState { copy(isLoadingApplicants = false) }
            }
        ) {
            val result = getJobApplicantsUseCase(GetJobApplicantsUseCase.Params(jobId))

            result.onSuccess { applicants ->
                Log.d(JobDetailsPresentationConstants.TAG, "Loaded ${applicants.size} applicants")

                // If job is no longer OPEN (someone was accepted), only show the accepted applicant
                val job = currentState.job
                val filteredApplicants = if (job != null && job.status != JobStatus.OPEN) {
                    applicants.filter { it.status == ApplicationStatus.ACCEPTED }
                } else {
                    applicants
                }

                Log.d(JobDetailsPresentationConstants.TAG, "Showing ${filteredApplicants.size} applicants (job status: ${job?.status})")
                setState { copy(applicants = filteredApplicants, isLoadingApplicants = false) }
            }.onFailure {
                setState { copy(isLoadingApplicants = false) }
            }
        }
    }

    private fun handleApplicantClick(applicant: Applicant) {
        setEffect { JobDetailsEffect.NavigateToApplicantProfile(applicant.userId) }
    }

    private fun handleAcceptApplicant(applicant: Applicant) {
        if (currentState.acceptingApplicantId != null) return

        val job = currentState.job ?: return
        val currentUserId = auth.currentUserOrNull()?.id ?: return

        Log.d(JobDetailsPresentationConstants.TAG, "Accepting applicant: ${applicant.userId}")
        setState { copy(acceptingApplicantId = applicant.userId) }

        launch(
            onError = { error ->
                Log.e(JobDetailsPresentationConstants.TAG, "Failed to accept applicant", error)
                setState { copy(acceptingApplicantId = null) }
                setEffect { JobDetailsEffect.ShowError(JobDetailsError.AcceptFailed) }
            }
        ) {
            // Step 1: Get or create conversation with the applicant
            val conversationResult = getOrCreateConversationUseCase(
                GetOrCreateConversationUseCase.Params(
                    jobId = jobId,
                    jobTitle = job.title,
                    currentUserId = currentUserId,
                    otherUserId = applicant.userId,
                    otherUserName = applicant.name,
                    otherUserPhotoUrl = applicant.photoUrl
                )
            )

            conversationResult.onSuccess { conversation ->
                Log.d(JobDetailsPresentationConstants.TAG, "Got conversation: ${conversation.id}")

                // Step 2: Get messages to find the pending offer
                val messages = messagingRepository.getMessages(conversation.id).first()
                Log.d(JobDetailsPresentationConstants.TAG, "Found ${messages.size} messages in conversation")
                messages.forEach { msg ->
                    Log.d(JobDetailsPresentationConstants.TAG, "Message: id=${msg.id}, type=${msg.type}, senderId=${msg.senderId}, offerStatus=${msg.offerStatus}")
                }
                Log.d(JobDetailsPresentationConstants.TAG, "Looking for offer from applicant: ${applicant.userId}")

                val pendingOffer = messages.find {
                    it.type == MessageType.OFFER &&
                    it.offerStatus == OfferStatus.PENDING &&
                    it.senderId == applicant.userId
                }

                if (pendingOffer != null) {
                    Log.d(JobDetailsPresentationConstants.TAG, "Found pending offer: ${pendingOffer.id}")

                    // Step 3: Accept the offer
                    acceptOfferUseCase(
                        AcceptOfferUseCase.Params(
                            messageId = pendingOffer.id,
                            conversationId = conversation.id,
                            jobId = jobId,
                            workerId = applicant.userId,
                            offerAmount = pendingOffer.offerAmount ?: job.price.toDouble()
                        )
                    )

                    Log.d(JobDetailsPresentationConstants.TAG, "Applicant accepted successfully")
                    setState { copy(acceptingApplicantId = null) }
                    setEffect { JobDetailsEffect.ShowAcceptedMessage(R.string.applicant_accepted) }

                    // Reload job details to reflect the new status
                    loadJobDetails()
                } else {
                    Log.w(JobDetailsPresentationConstants.TAG, "No pending offer found, sending offer and accepting directly")

                    // No offer exists - send an offer from employer and accept it
                    val offerResult = sendOfferUseCase(
                        SendOfferUseCase.Params(
                            conversationId = conversation.id,
                            senderId = currentUserId,
                            amount = job.price.toDouble()
                        )
                    )

                    offerResult.onSuccess { message ->
                        Log.d(JobDetailsPresentationConstants.TAG, "Sent offer: ${message.id}, now accepting")

                        // Accept the offer we just sent
                        acceptOfferUseCase(
                            AcceptOfferUseCase.Params(
                                messageId = message.id,
                                conversationId = conversation.id,
                                jobId = jobId,
                                workerId = applicant.userId,
                                offerAmount = job.price.toDouble()
                            )
                        )

                        Log.d(JobDetailsPresentationConstants.TAG, "Applicant accepted successfully (via new offer)")
                        setState { copy(acceptingApplicantId = null) }
                        setEffect { JobDetailsEffect.ShowAcceptedMessage(R.string.applicant_accepted) }

                        // Reload job details to reflect the new status
                        loadJobDetails()
                    }.onFailure { error ->
                        Log.e(JobDetailsPresentationConstants.TAG, "Failed to send offer for acceptance", error)
                        setState { copy(acceptingApplicantId = null) }
                        setEffect { JobDetailsEffect.ShowError(JobDetailsError.AcceptFailed) }
                    }
                }
            }.onFailure { error ->
                Log.e(JobDetailsPresentationConstants.TAG, "Failed to get conversation", error)
                setState { copy(acceptingApplicantId = null) }
                setEffect { JobDetailsEffect.ShowError(JobDetailsError.AcceptFailed) }
            }
        }
    }

    private fun handleAssignedWorkerClick() {
        currentState.assignedWorker?.let { worker ->
            setEffect { JobDetailsEffect.NavigateToApplicantProfile(worker.userId) }
        }
    }

    private fun loadAssignedWorker(workerId: String) {
        Log.d(JobDetailsPresentationConstants.TAG, "Loading assigned worker: $workerId")
        setState { copy(isLoadingAssignedWorker = true) }

        launch(
            onError = { error ->
                Log.e(JobDetailsPresentationConstants.TAG, "Failed to load assigned worker", error)
                setState { copy(isLoadingAssignedWorker = false) }
            }
        ) {
            val result = getAssignedWorkerUseCase(GetAssignedWorkerUseCase.Params(workerId))

            result.onSuccess { worker ->
                Log.d(JobDetailsPresentationConstants.TAG, "Loaded assigned worker: ${worker.name}")
                setState { copy(assignedWorker = worker, isLoadingAssignedWorker = false) }
            }.onFailure {
                setState { copy(isLoadingAssignedWorker = false) }
            }
        }
    }

    private fun handleFinishJob() {
        val job = currentState.job ?: return
        val worker = currentState.assignedWorker ?: return
        val currentUserId = auth.currentUserOrNull()?.id ?: return

        if (currentState.isFinishingJob) return

        setState { copy(showFinishJobDialog = false, isFinishingJob = true) }

        launch(
            onError = { error ->
                Log.e(JobDetailsPresentationConstants.TAG, "Failed to finish job", error)
                setState { copy(isFinishingJob = false) }
                setEffect { JobDetailsEffect.ShowError(JobDetailsError.FinishJobFailed) }
            }
        ) {
            // First get or create the conversation to get conversationId
            val conversationResult = getOrCreateConversationUseCase(
                GetOrCreateConversationUseCase.Params(
                    jobId = jobId,
                    jobTitle = job.title,
                    currentUserId = currentUserId,
                    otherUserId = worker.userId,
                    otherUserName = worker.name,
                    otherUserPhotoUrl = worker.photoUrl
                )
            )

            conversationResult.onSuccess { conversation ->
                // Now mark the job as completed
                val completeResult = markJobAsCompletedUseCase(
                    MarkJobAsCompletedUseCase.Params(
                        jobId = jobId,
                        conversationId = conversation.id
                    )
                )

                completeResult.onSuccess {
                    Log.d(JobDetailsPresentationConstants.TAG, "Job marked as completed")
                    // Update the job status locally
                    setState {
                        copy(
                            isFinishingJob = false,
                            job = job.copy(status = JobStatus.COMPLETED)
                        )
                    }
                    setEffect { JobDetailsEffect.ShowJobCompletedMessage(R.string.job_completed) }
                }.onFailure { error ->
                    Log.e(JobDetailsPresentationConstants.TAG, "Failed to mark job as completed", error)
                    setState { copy(isFinishingJob = false) }
                    setEffect { JobDetailsEffect.ShowError(JobDetailsError.FinishJobFailed) }
                }
            }.onFailure { error ->
                Log.e(JobDetailsPresentationConstants.TAG, "Failed to get conversation", error)
                setState { copy(isFinishingJob = false) }
                setEffect { JobDetailsEffect.ShowError(JobDetailsError.FinishJobFailed) }
            }
        }
    }
}
