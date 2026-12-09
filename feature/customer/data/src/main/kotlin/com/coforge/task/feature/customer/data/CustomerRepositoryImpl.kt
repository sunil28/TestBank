package com.coforge.task.feature.customer.data

import com.coforge.task.core.common.AppError
import com.coforge.task.core.common.Outcome
import com.coforge.task.feature.customer.domain.Customer
import com.coforge.task.feature.customer.domain.CustomerRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import retrofit2.HttpException
import java.io.IOException
import java.util.concurrent.atomic.AtomicInteger
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CustomerRepositoryImpl @Inject constructor(
    private val api: JsonPlaceholderApi,
) : CustomerRepository {

    private val mutex = Mutex()

    @Volatile
    private var cached: Customer? = null

    // Bumped on clear() so a response that was in flight during logout is not cached.
    private val generation = AtomicInteger(0)

    override suspend fun getCustomer(forceRefresh: Boolean): Outcome<Customer> {
        if (!forceRefresh) cached?.let { return Outcome.Success(it) }
        return mutex.withLock {
            if (!forceRefresh) cached?.let { return@withLock Outcome.Success(it) }
            val startedAt = generation.get()
            val result = fetch()
            if (result is Outcome.Success && generation.get() == startedAt) {
                cached = result.data
            }
            result
        }
    }

    override fun clear() {
        generation.incrementAndGet()
        cached = null
    }

    private suspend fun fetch(): Outcome<Customer> = try {
        val first = api.getUsers().firstOrNull()
        if (first == null) {
            Outcome.Failure(AppError.NotFound)
        } else {
            Outcome.Success(first.toDomain())
        }
    } catch (e: CancellationException) {
        throw e
    } catch (e: IOException) {
        Outcome.Failure(AppError.Network)
    } catch (e: HttpException) {
        Outcome.Failure(AppError.Server(e.code()))
    } catch (e: Exception) {
        Outcome.Failure(AppError.Unknown)
    }
}

internal fun UserDto.toDomain() = Customer(id = id, name = name, username = username, email = email)
