package com.poslic.features.job_details.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.job_details.domain.model.AssignedWorker
import com.poslic.features.job_details.domain.repository.JobDetailsRepository

class GetAssignedWorkerUseCase(
    private val repository: JobDetailsRepository
) : BaseUseCaseParams<GetAssignedWorkerUseCase.Params, AssignedWorker>() {

    override suspend fun execute(params: Params): AssignedWorker {
        return repository.getAssignedWorker(params.userId)
    }

    data class Params(val userId: String)
}
