package com.example.lab6

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests covering the Kotlin fundamentals from Unit 3 Pathway 1:
 * generics, enum and data classes, objects, extension functions,
 * collections and scope functions.
 */
class KotlinFundamentalsTests {

    // Generics
    private class Box<T>(val value: T)

    private fun <T> List<T>.secondOrNull(): T? = if (size > 1) this[1] else null

    // Enum class
    private enum class Priority(val weight: Int) {
        LOW(1), MEDIUM(2), HIGH(3)
    }

    // Data class + object
    private data class Task(val title: String, val priority: Priority = Priority.LOW)

    private object TaskRepository {
        val tasks = mutableListOf<Task>()
        fun add(task: Task) = tasks.add(task)
        fun clear() = tasks.clear()
    }

    // Extension function
    private fun String.initials(): String =
        split(" ").filter { it.isNotBlank() }.map { it.first().uppercase() }.joinToString("")

    // Higher-order function
    private fun <T> List<T>.customFilter(predicate: (T) -> Boolean): List<T> {
        val result = mutableListOf<T>()
        for (item in this) {
            if (predicate(item)) result.add(item)
        }
        return result
    }

    @Test
    fun genericBox_preservesType() {
        val intBox = Box(42)
        val stringBox = Box("Compose")
        assertEquals(42, intBox.value)
        assertEquals("Compose", stringBox.value)
    }

    @Test
    fun listExtension_secondOrNull() {
        assertEquals(2, listOf(1, 2, 3).secondOrNull())
        assertEquals(null, listOf(1).secondOrNull())
        assertEquals(null, emptyList<Int>().secondOrNull())
    }

    @Test
    fun dataClass_equalityAndCopy() {
        val task = Task("Read docs")
        val copy = task.copy(priority = Priority.HIGH)
        val same = Task("Read docs")
        assertEquals(task, same)
        assertEquals(Priority.HIGH, copy.priority)
        assertEquals("Read docs", copy.title)
        assertFalse(task == copy)
    }

    @Test
    fun enumValues_haveWeights() {
        assertEquals(listOf(1, 2, 3), Priority.entries.map { it.weight })
        assertEquals(Priority.HIGH, Priority.entries.maxByOrNull { it.weight })
    }

    @Test
    fun objectSingleton_sharesState() {
        TaskRepository.clear()
        TaskRepository.add(Task("Practice Compose"))
        TaskRepository.add(Task("Write tests"))
        assertEquals(2, TaskRepository.tasks.size)
        TaskRepository.clear()
        assertTrue(TaskRepository.tasks.isEmpty())
    }

    @Test
    fun collectionOperations_groupAndSort() {
        val numbers = listOf(5, 1, 4, 2, 3)
        assertEquals(listOf(1, 2, 3, 4, 5), numbers.sorted())
        assertEquals(15, numbers.sum())
        val byParity = numbers.groupBy { it % 2 == 0 }
        assertEquals(listOf(4, 2), byParity[true])
        assertEquals(listOf(5, 1, 3), byParity[false])
    }

    @Test
    fun extensionFunction_buildsInitials() {
        assertEquals("AKC", "android kotlin compose".initials())
        assertEquals("T", "test".initials())
    }

    @Test
    fun higherOrderFunction_filtersLikeStdlib() {
        val values = listOf(1, 2, 3, 4, 5, 6)
        assertEquals(listOf(2, 4, 6), values.customFilter { it % 2 == 0 })
        assertEquals(listOf(4, 5, 6), values.customFilter { it > 3 })
    }

    @Test
    fun scopeFunctions_letApplyRunAlso() {
        val task = Task("Learn Kotlin")
        val length = task.let { it.title.length }
        assertEquals(12, length)

        val updated = task.apply { }
        assertEquals(task, updated)

        val withRun = task.run { "$title:${priority.weight}" }
        assertEquals("Learn Kotlin:1", withRun)

        val logged = mutableListOf<String>()
        listOf(1, 2, 3).forEach { logged.add(it.toString()) }
        assertEquals(listOf("1", "2", "3"), logged)
    }
}
