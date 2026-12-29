package com.example

import com.example.model.Difficulty
import com.example.model.GameRecord
import com.example.model.calculateStars
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun difficultyGridSizesMatchSpec() {
        assertEquals(6, Difficulty.EASY.pairCount)
        assertEquals(12, Difficulty.EASY.totalCards)
        assertEquals(8, Difficulty.MEDIUM.pairCount)
        assertEquals(16, Difficulty.MEDIUM.totalCards)
        assertEquals(10, Difficulty.HARD.pairCount)
        assertEquals(20, Difficulty.HARD.totalCards)
    }

    @Test
    fun calculateStarsMatchesRules() {
        // Easy: 6 pairs
        assertEquals(3, calculateStars(pairs = 6, moves = 6))
        assertEquals(3, calculateStars(pairs = 6, moves = 9))
        assertEquals(2, calculateStars(pairs = 6, moves = 10))
        assertEquals(2, calculateStars(pairs = 6, moves = 12))
        assertEquals(1, calculateStars(pairs = 6, moves = 13))

        // Hard: 10 pairs
        assertEquals(3, calculateStars(pairs = 10, moves = 13))
        assertEquals(2, calculateStars(pairs = 10, moves = 20))
        assertEquals(1, calculateStars(pairs = 10, moves = 21))
    }

    @Test
    fun recordComparisonPrefersFewerMovesThenFasterTime() {
        val current = GameRecord(moves = 10, durationSeconds = 30)
        assertTrue(GameRecord(moves = 9, durationSeconds = 60).isBetterThan(current))
        assertTrue(GameRecord(moves = 10, durationSeconds = 25).isBetterThan(current))
        assertFalse(GameRecord(moves = 10, durationSeconds = 30).isBetterThan(current))
        assertFalse(GameRecord(moves = 10, durationSeconds = 35).isBetterThan(current))
        assertFalse(GameRecord(moves = 11, durationSeconds = 10).isBetterThan(current))
        assertTrue(current.isBetterThan(null))
    }
}
