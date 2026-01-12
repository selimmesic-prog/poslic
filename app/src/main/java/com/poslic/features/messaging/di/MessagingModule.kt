package com.poslic.features.messaging.di

import com.poslic.features.messaging.data.repository.MessagingRepositoryImpl
import com.poslic.features.messaging.domain.repository.MessagingRepository
import com.poslic.features.messaging.domain.usecase.AcceptOfferUseCase
import com.poslic.features.messaging.domain.usecase.GetOrCreateConversationUseCase
import com.poslic.features.messaging.domain.usecase.MarkJobAsCompletedUseCase
import com.poslic.features.messaging.domain.usecase.SendOfferUseCase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val messagingModule = module {
    // Repository
    singleOf(::MessagingRepositoryImpl) bind MessagingRepository::class

    // Use Cases
    singleOf(::SendOfferUseCase)
    singleOf(::AcceptOfferUseCase)
    singleOf(::GetOrCreateConversationUseCase)
    singleOf(::MarkJobAsCompletedUseCase)
}
