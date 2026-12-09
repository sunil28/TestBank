package com.coforge.task

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.coforge.task.feature.login.domain.SessionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val sessionManager: SessionManager,
) : ViewModel() {

    private val _ready = MutableStateFlow(false)
    val ready: StateFlow<Boolean> = _ready.asStateFlow()

    val isLoggedIn: Boolean get() = sessionManager.session.value != null

    init {
        // Keeps the splash visible for a moment so the logo can be seen.
        viewModelScope.launch {
            delay(SPLASH_MIN_MS)
            _ready.value = true
        }
    }

    private companion object {
        const val SPLASH_MIN_MS = 800L
    }
}
