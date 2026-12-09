package com.coforge.task.feature.login.domain

import kotlinx.coroutines.flow.StateFlow

interface SessionManager {
    val session: StateFlow<Session?>
    fun start(session: Session)
    fun end()
}
