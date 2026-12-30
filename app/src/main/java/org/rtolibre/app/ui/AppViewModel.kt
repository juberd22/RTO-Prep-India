package org.rtolibre.app.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.rtolibre.app.data.AppLanguage
import org.rtolibre.app.data.AppPreferences
import org.rtolibre.app.data.AppPreferencesStore
import org.rtolibre.app.data.ExamResult
import org.rtolibre.app.data.ThemeMode

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val store = AppPreferencesStore(application.applicationContext)

    val preferences: StateFlow<AppPreferences> = store.preferencesFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppPreferences()
    )

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch { store.setLanguage(language) }
    }

    fun toggleLanguage() {
        val next = if (preferences.value.language == AppLanguage.ENGLISH) {
            AppLanguage.HINDI
        } else {
            AppLanguage.ENGLISH
        }
        setLanguage(next)
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { store.setThemeMode(mode) }
    }

    fun toggleBookmark(questionId: Int) {
        viewModelScope.launch { store.toggleBookmark(questionId) }
    }

    fun recordPracticeAnswer(isCorrect: Boolean) {
        viewModelScope.launch { store.recordPracticeAnswer(isCorrect) }
    }

    fun saveExamResult(score: Int, total: Int, passed: Boolean, timeTakenSeconds: Int) {
        val now = System.currentTimeMillis()
        val result = ExamResult(
            id = now,
            timestampMillis = now,
            score = score,
            total = total,
            passed = passed,
            timeTakenSeconds = timeTakenSeconds
        )
        viewModelScope.launch { store.addExamResult(result) }
    }

    fun clearProgress() {
        viewModelScope.launch { store.clearProgress() }
    }
}
