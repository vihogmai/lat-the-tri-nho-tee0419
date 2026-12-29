package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.model.Difficulty
import com.example.model.GameRecord

class RecordStorage(private val prefs: SharedPreferences) {

    constructor(context: Context) : this(
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    )

    fun getRecord(difficulty: Difficulty): GameRecord? {
        val movesKey = movesKey(difficulty)
        val durationKey = durationKey(difficulty)
        if (!prefs.contains(movesKey) || !prefs.contains(durationKey)) {
            return null
        }
        val moves = prefs.getInt(movesKey, -1)
        val durationSeconds = prefs.getInt(durationKey, -1)
        if (moves <= 0 || durationSeconds < 0) {
            return null
        }
        return GameRecord(moves = moves, durationSeconds = durationSeconds)
    }

    fun getAllRecords(): Map<Difficulty, GameRecord> {
        val result = mutableMapOf<Difficulty, GameRecord>()
        Difficulty.entries.forEach { difficulty ->
            val record = getRecord(difficulty)
            if (record != null) {
                result[difficulty] = record
            }
        }
        return result
    }

    fun saveIfBestRecord(difficulty: Difficulty, candidate: GameRecord): Boolean {
        val currentBest = getRecord(difficulty)
        if (!candidate.isBetterThan(currentBest)) {
            return false
        }
        prefs.edit()
            .putInt(movesKey(difficulty), candidate.moves)
            .putInt(durationKey(difficulty), candidate.durationSeconds)
            .apply()
        return true
    }

    fun clearAllRecords() {
        val editor = prefs.edit()
        Difficulty.entries.forEach { difficulty ->
            editor.remove(movesKey(difficulty))
            editor.remove(durationKey(difficulty))
        }
        editor.apply()
    }

    fun getDarkThemePreference(): Boolean? {
        if (!prefs.contains(KEY_DARK_THEME)) return null
        return prefs.getBoolean(KEY_DARK_THEME, false)
    }

    fun saveDarkThemePreference(isDark: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_THEME, isDark).apply()
    }

    private fun movesKey(difficulty: Difficulty): String = "best_moves_${difficulty.storageKey}"
    private fun durationKey(difficulty: Difficulty): String = "best_time_${difficulty.storageKey}"

    companion object {
        private const val PREFS_NAME = "lat_the_tri_nho_prefs"
        private const val KEY_DARK_THEME = "dark_theme_enabled"
    }
}
