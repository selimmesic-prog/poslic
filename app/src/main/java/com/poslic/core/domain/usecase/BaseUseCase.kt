package com.poslic.core.domain.usecase

/**
 * Base use case without parameters.
 * Returns Result<R> to handle success/failure.
 *
 * Example:
 * ```
 * class GetCurrentUserUseCase(
 *     private val repository: AuthRepository
 * ) : BaseUseCase<User?>() {
 *     override suspend fun execute(): User? = repository.getCurrentUser()
 * }
 * ```
 */
abstract class BaseUseCase<R> {

    suspend operator fun invoke(): Result<R> {
        return try {
            Result.success(execute())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    protected abstract suspend fun execute(): R
}

/**
 * Base use case with parameters.
 * Returns Result<R> to handle success/failure.
 *
 * Example:
 * ```
 * class LoginUseCase(
 *     private val repository: AuthRepository
 * ) : BaseUseCaseParams<LoginUseCase.Params, User>() {
 *
 *     override suspend fun execute(params: Params): User {
 *         return repository.login(params.email, params.password)
 *     }
 *
 *     data class Params(val email: String, val password: String)
 * }
 * ```
 */
abstract class BaseUseCaseParams<P, R> {

    suspend operator fun invoke(params: P): Result<R> {
        return try {
            Result.success(execute(params))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    protected abstract suspend fun execute(params: P): R
}

/**
 * Base use case that returns a Flow.
 * Use for observing real-time data streams.
 *
 * Example:
 * ```
 * class ObserveMessagesUseCase(
 *     private val repository: MessagingRepository
 * ) : BaseFlowUseCase<String, List<Message>>() {
 *
 *     override fun execute(params: String): Flow<List<Message>> {
 *         return repository.observeMessages(conversationId = params)
 *     }
 * }
 * ```
 */
abstract class BaseFlowUseCase<P, R> {

    operator fun invoke(params: P): kotlinx.coroutines.flow.Flow<R> = execute(params)

    protected abstract fun execute(params: P): kotlinx.coroutines.flow.Flow<R>
}

/**
 * Base use case that returns a Flow without parameters.
 */
abstract class BaseFlowUseCaseNoParams<R> {

    operator fun invoke(): kotlinx.coroutines.flow.Flow<R> = execute()

    protected abstract fun execute(): kotlinx.coroutines.flow.Flow<R>
}
