package com.example.lab5

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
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
    fun amountInput_acceptsOnlyNumbers() {
        listOf("", "10", "10.5", "10,5", "9999999").forEach {
            assertTrue("\"$it\" should be accepted", it.matches(amountInputRegex))
        }
        listOf("abc", "10a", "1.2.3", "-5", "1 000", "10.555").forEach {
            assertFalse("\"$it\" should be rejected", it.matches(amountInputRegex))
        }
    }

    @Test
    fun tipInput_acceptsOnlyNumbersFrom0To100() {
        listOf("", "0", "5", "15", "99", "100").forEach {
            assertTrue("\"$it\" should be accepted", it.matches(tipInputRegex))
        }
        listOf("abc", "101", "15%", "-1", "1.5", " 15").forEach {
            assertFalse("\"$it\" should be rejected", it.matches(tipInputRegex))
        }
    }
}
