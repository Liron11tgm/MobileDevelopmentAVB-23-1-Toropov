package com.example.lab5

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test
import java.text.NumberFormat

/**
 * Локальные тесты бизнес-логики калькулятора чаевых
 * (codelab «Write automated tests»).
 */
class TipCalculatorTests {

    @Test
    fun calculateTip_20PercentNoRoundup() {
        val amount = 10.00
        val tipPercent = 20.00
        val expectedTip = NumberFormat.getCurrencyInstance().format(2)
        val actualTip = calculateTip(amount = amount, tipPercent = tipPercent, roundUp = false)
        assertEquals(expectedTip, actualTip)
    }

    @Test
    fun calculateTip_15PercentNoRoundup_keepsFraction() {
        val amount = 10.00
        val tipPercent = 15.00
        val expectedTip = NumberFormat.getCurrencyInstance().format(1.5)
        val actualTip = calculateTip(amount = amount, tipPercent = tipPercent, roundUp = false)
        assertEquals(expectedTip, actualTip)
    }

    @Test
    fun calculateTip_15PercentRoundUp_roundsToTwo() {
        val amount = 10.00
        val tipPercent = 15.00
        val expectedTip = NumberFormat.getCurrencyInstance().format(2)
        val actualTip = calculateTip(amount = amount, tipPercent = tipPercent, roundUp = true)
        assertEquals(expectedTip, actualTip)
    }

    @Test
    fun calculateTip_zeroPercent_isZero() {
        val expectedTip = NumberFormat.getCurrencyInstance().format(0)
        val actualTip = calculateTip(amount = 1000.0, tipPercent = 0.0, roundUp = false)
        assertEquals(expectedTip, actualTip)
    }

    @Test
    fun calculateTip_roundUpChangesResult() {
        val noRound = calculateTip(amount = 100.0, tipPercent = 12.34, roundUp = false)
        val rounded = calculateTip(amount = 100.0, tipPercent = 12.34, roundUp = true)
        assertNotEquals(noRound, rounded)
    }

    @Test
    fun tipVerdict_isNeverBlank() {
        listOf(0.0, 5.0, 10.0, 15.0, 25.0, 100.0).forEach { percent ->
            assert(tipVerdict(percent).isNotBlank())
        }
    }
}
