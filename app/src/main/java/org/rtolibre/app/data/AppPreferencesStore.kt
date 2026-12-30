package org.rtolibre.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "rto_libre_prefs")

class AppPreferencesStore(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("language")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val BOOKMARKS = stringSetPreferencesKey("bookmarked_ids")
        val PRACTICED_COUNT = intPreferencesKey("practiced_count")
        val PRACTICE_CORRECT = intPreferencesKey("practice_correct_count")
        val EXAM_HISTORY = stringPreferencesKey("exam_history_json")
    }

    val preferencesFlow: Flow<AppPreferences> = context.dataStore.data.map { prefs ->
        val language = AppLanguage.fromCode(prefs[Keys.LANGUAGE] ?: AppLanguage.ENGLISH.code)
        val themeMode = ThemeMode.fromKey(prefs[Keys.THEME_MODE] ?: ThemeMode.SYSTEM.key)
        val bookmarks = prefs[Keys.BOOKMARKS]
            ?.mapNotNull { it.toIntOrNull() }
            ?.toSet()
            ?: emptySet()
        val practicedCount = prefs[Keys.PRACTICED_COUNT] ?: 0
        val practiceCorrect = prefs[Keys.PRACTICE_CORRECT] ?: 0
        val history = decodeHistory(prefs[Keys.EXAM_HISTORY])

        AppPreferences(
            language = language,
            themeMode = themeMode,
            bookmarkedIds = bookmarks,
            practicedCount = practicedCount,
            practiceCorrectCount = practiceCorrect,
            examHistory = history
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { it[Keys.LANGUAGE] = language.code }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { it[Keys.THEME_MODE] = mode.key }
    }

    suspend fun toggleBookmark(questionId: Int) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKS]?.toMutableSet() ?: mutableSetOf()
            val key = questionId.toString()
            if (current.contains(key)) {
                current.remove(key)
            } else {
                current.add(key)
            }
            prefs[Keys.BOOKMARKS] = current
        }
    }

    suspend fun recordPracticeAnswer(isCorrect: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.PRACTICED_COUNT] = (prefs[Keys.PRACTICED_COUNT] ?: 0) + 1
            if (isCorrect) {
                prefs[Keys.PRACTICE_CORRECT] = (prefs[Keys.PRACTICE_CORRECT] ?: 0) + 1
            }
        }
    }

    suspend fun addExamResult(result: ExamResult) {
        context.dataStore.edit { prefs ->
            val existing = decodeHistory(prefs[Keys.EXAM_HISTORY]).toMutableList()
            existing.add(0, result)
            val trimmed = existing.take(50)
            prefs[Keys.EXAM_HISTORY] = encodeHistory(trimmed)
        }
    }

    suspend fun clearProgress() {
        context.dataStore.edit { prefs ->
            prefs.remove(Keys.PRACTICED_COUNT)
            prefs.remove(Keys.PRACTICE_CORRECT)
            prefs.remove(Keys.EXAM_HISTORY)
        }
    }

    private fun encodeHistory(list: List<ExamResult>): String {
        val array = JSONArray()
        list.forEach { r ->
            val obj = JSONObject()
                .put("id", r.id)
                .put("ts", r.timestampMillis)
                .put("score", r.score)
                .put("total", r.total)
                .put("passed", r.passed)
                .put("timeSec", r.timeTakenSeconds)
            array.put(obj)
        }
        return array.toString()
    }

    private fun decodeHistory(raw: String?): List<ExamResult> {
        if (raw.isNullOrBlank()) return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            List(array.length()) { index ->
                val obj = array.getJSONObject(index)
                ExamResult(
                    id = obj.getLong("id"),
                    timestampMillis = obj.getLong("ts"),
                    score = obj.getInt("score"),
                    total = obj.getInt("total"),
                    passed = obj.getBoolean("passed"),
                    timeTakenSeconds = obj.getInt("timeSec")
                )
            }
        }.getOrDefault(emptyList())
    }
}
