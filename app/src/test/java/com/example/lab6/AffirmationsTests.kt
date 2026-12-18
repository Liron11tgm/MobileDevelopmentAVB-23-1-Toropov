package com.example.lab6

import com.example.lab6.data.Datasource
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests for the Affirmations codelab data.
 */
class AffirmationsTests {

    @Test
    fun loadAffirmations_returnsTenAffirmations() {
        val affirmations = Datasource().loadAffirmations()
        assertEquals(10, affirmations.size)
    }

    @Test
    fun loadAffirmations_hasDistinctStringsAndImages() {
        val affirmations = Datasource().loadAffirmations()
        assertEquals(10, affirmations.map { it.stringResourceId }.toSet().size)
        assertEquals(10, affirmations.map { it.imageResourceId }.toSet().size)
        assertTrue(affirmations.all { it.stringResourceId != 0 && it.imageResourceId != 0 })
    }
}
