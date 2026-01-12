package com.poslic.features.profile.domain.usecase

import android.net.Uri
import com.poslic.core.domain.usecase.BaseUseCaseParams
import com.poslic.features.profile.domain.repository.ProfileRepository

/**
 * Use case to upload a profile photo.
 * Returns the download URL of the uploaded image.
 */
class UploadProfilePhotoUseCase(
    private val repository: ProfileRepository
) : BaseUseCaseParams<UploadProfilePhotoUseCase.Params, String>() {

    override suspend fun execute(params: Params): String {
        return repository.uploadProfilePhoto(params.imageUri)
    }

    data class Params(
        val imageUri: Uri
    )
}
