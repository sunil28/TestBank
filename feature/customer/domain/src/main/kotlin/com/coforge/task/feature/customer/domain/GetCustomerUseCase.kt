package com.coforge.task.feature.customer.domain

import com.coforge.task.core.common.Outcome

class GetCustomerUseCase(private val repository: CustomerRepository) {
    suspend operator fun invoke(forceRefresh: Boolean = false): Outcome<Customer> =
        repository.getCustomer(forceRefresh)
}
