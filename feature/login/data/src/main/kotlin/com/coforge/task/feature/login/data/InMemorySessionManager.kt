package com.coforge.task.feature.login.data

import com.coforge.task.feature.login.domain.Session
import com.coforge.task.feature.login.domain.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemorySessionManager @Inject constructor() : SessionManager {
    private val current = MutableStateFlow<Session?>(null)
    override val session: StateFlow<Session?> = current.asStateFlow()

    override fun start(session: Session) {
        current.value = session
    }

    override fun end() {
        current.value = null
    }
}
