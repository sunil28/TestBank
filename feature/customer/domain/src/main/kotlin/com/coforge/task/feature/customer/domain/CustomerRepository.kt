package com.coforge.task.feature.customer.domain

import com.coforge.task.core.common.Outcome

interface CustomerRepository {
    suspend fun getCustomer(forceRefresh: Boolean = false): Outcome<Customer>
    fun clear()
}
