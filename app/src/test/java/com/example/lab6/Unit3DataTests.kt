package com.example.lab6

import com.example.lab6.data.DataSource
import com.example.lab6.data.HeroesDataSource
import com.example.lab6.model.dogs
import com.example.lab6.model.thirtyDaysTips
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests for the data used by the Unit 3 apps.
 */
class Unit3DataTests {

    @Test
    fun heroes_returnsSixHeroesWithDistinctImages() {
        val heroes = HeroesDataSource.heroes
        assertEquals(6, heroes.size)
        assertEquals(6, heroes.map { it.image }.toSet().size)
        assertTrue(heroes.all { it.name != 0 && it.description != 0 && it.image != 0 })
    }

    @Test
    fun dogs_returnsNineDogsWithValidAges() {
        assertEquals(9, dogs.size)
        assertEquals(9, dogs.map { it.imageResourceId }.toSet().size)
        assertEquals(9, dogs.map { it.name }.toSet().size)
        assertTrue(dogs.all { it.age > 0 && it.hobbies != 0 })
    }

    @Test
    fun topics_returns24TopicsWithPositiveCourseCounts() {
        val topics = DataSource().loadTopics()
        assertEquals(24, topics.size)
        assertEquals(24, topics.map { it.name }.toSet().size)
        assertEquals(24, topics.map { it.imageRes }.toSet().size)
        assertTrue(topics.all { it.availableCourses > 0 })
    }

    @Test
    fun thirtyDaysTips_containsDaysOneThroughThirty() {
        assertEquals(30, thirtyDaysTips.size)
        assertEquals((1..30).toList(), thirtyDaysTips.map { it.day })
        assertEquals(30, thirtyDaysTips.map { it.tip }.toSet().size)
    }
}
