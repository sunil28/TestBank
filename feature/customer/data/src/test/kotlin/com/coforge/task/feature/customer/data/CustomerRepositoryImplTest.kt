package com.coforge.task.feature.customer.data

import com.coforge.task.core.common.AppError
import com.coforge.task.core.common.Outcome
import com.coforge.task.feature.customer.domain.Customer
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.IOException

class CustomerRepositoryImplTest {

    private val api = mockk<JsonPlaceholderApi>()
    private val repository = CustomerRepositoryImpl(api)

    @Test
    fun firstUserIsMapped_andCachedAfterFirstCall() = runTest {
        coEvery { api.getUsers() } returns listOf(
            UserDto(1, "Leanne Graham", "Bret", "Sincere@april.biz"),
            UserDto(2, "Ervin Howell", "Antonette", "Shanna@melissa.tv"),
        )

        val first = repository.getCustomer()
        val second = repository.getCustomer()

        val expected = Outcome.Success(Customer(1, "Leanne Graham", "Bret", "Sincere@april.biz"))
        assertEquals(expected, first)
        assertEquals(expected, second)
        coVerify(exactly = 1) { api.getUsers() }
    }

    @Test
    fun ioException_isMappedToNetworkError() = runTest {
        coEvery { api.getUsers() } throws IOException("offline")

        val result = repository.getCustomer()

        assertEquals(Outcome.Failure(AppError.Network), result)
    }
}
