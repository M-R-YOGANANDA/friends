package com.focuscircle.app

import android.content.Context
import android.provider.Settings
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class Circle(val id: String, val name: String, val icon: String, val members: Int, val accent: Long)
data class FocusState(val running: Boolean = false, val seconds: Int = 0, val title: String = "Deep work")
data class AppState(val displayName: String = "", val onboarded: Boolean = false, val circles: List<Circle> = emptyList(), val focus: FocusState = FocusState(), val shareScore: Boolean = true, val shareActivity: Boolean = false)

@HiltViewModel
class AppViewModel @Inject constructor(@ApplicationContext private val context: Context) : ViewModel() {
    private val prefs = context.getSharedPreferences("focuscircle", Context.MODE_PRIVATE)
    private val _state = MutableStateFlow(load())
    val state: StateFlow<AppState> = _state.asStateFlow()
    private fun load() = AppState(prefs.getString("name", "") ?: "", prefs.getBoolean("onboarded", false), listOf(Circle("general", "General Friends", "◎", 1, 0xFF5B5FEF), Circle("study", "CSE Study Group", "⌘", 1, 0xFF15AABF)))
    fun completeOnboarding(name: String) { val clean = name.trim().ifBlank { "Focus friend" }; prefs.edit().putString("name", clean).putBoolean("onboarded", true).apply(); _state.value = _state.value.copy(displayName = clean, onboarded = true) }
    fun toggleFocus() { val f = _state.value.focus; _state.value = _state.value.copy(focus = f.copy(running = !f.running)); prefs.edit().putBoolean("focus", !f.running).apply() }
    fun toggleActivity() { _state.value = _state.value.copy(shareActivity = !_state.value.shareActivity) }
    fun createCircle(name: String) { if (name.isBlank()) return; _state.value = _state.value.copy(circles = _state.value.circles + Circle(UUID.randomUUID().toString(), name.trim(), "✦", 1, 0xFF7C4DFF)) }
}
