package com.example.lab5

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Локальные тесты логики кубика и галереи. */
class DiceAndGalleryTests {

    @Test
    fun diceImageResource_mapsAllSixFacesToDistinctDrawables() {
        val resources = (1..6).map { diceImageResource(it) }
        assertEquals(6, resources.toSet().size)
    }

    @Test
    fun diceImageResource_outOfRangeFallsBackToSix() {
        assertEquals(diceImageResource(6), diceImageResource(42))
    }

    @Test
    fun diceVerdict_isNeverBlank() {
        (1..6).forEach { result ->
            assertTrue(diceVerdict(result).isNotBlank())
        }
    }

    @Test
    fun nextArtIndex_wrapsAroundFromLastToFirst() {
        assertEquals(0, nextArtIndex(2, 3))
        assertEquals(1, nextArtIndex(0, 3))
    }

    @Test
    fun previousArtIndex_wrapsAroundFromFirstToLast() {
        assertEquals(2, previousArtIndex(0, 3))
        assertEquals(0, previousArtIndex(1, 3))
    }

    @Test
    fun artCollection_containsThreeArtworks() {
        assertEquals(3, artCollection.size)
        assertTrue(artCollection.all { it.title.isNotBlank() && it.description.isNotBlank() })
    }
}
