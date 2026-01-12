package com.poslic.features.job_details.domain.usecase

import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.job_details.domain.model.Applicant
import com.poslic.features.job_details.domain.repository.JobDetailsRepository

class GetJobApplicantsUseCase(
    private val repository: JobDetailsRepository
) : BaseUseCaseParams<GetJobApplicantsUseCase.Params, List<Applicant>>() {

    override suspend fun execute(params: Params): List<Applicant> {
        return repository.getJobApplicants(params.jobId)
    }

    data class Params(val jobId: String)
}
