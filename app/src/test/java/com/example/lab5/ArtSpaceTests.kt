package com.example.lab5

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Local unit tests for the Art Space gallery navigation logic. */
class ArtSpaceTests {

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
        assertTrue(artCollection.all { it.title.isNotBlank() && it.artist.isNotBlank() })
    }
}
