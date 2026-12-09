package com.coforge.task.feature.profile.domain

import com.coforge.task.feature.customer.domain.CustomerRepository
import com.coforge.task.feature.login.domain.SessionManager

class LogoutUseCase(
    private val sessionManager: SessionManager,
    private val customerRepository: CustomerRepository,
) {
    operator fun invoke() {
        sessionManager.end()
        customerRepository.clear()
    }
}
