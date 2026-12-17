package com.example.lab5

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.lab5.ui.theme.Lab5Theme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.text.NumberFormat

/**
 * Инструментальные UI-тесты калькулятора чаевых
 * (codelab «Write automated tests»).
 */
@RunWith(AndroidJUnit4::class)
class TipUITests {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calculate_20_percent_tip() {
        composeTestRule.setContent {
            Lab5Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TipTimeLayout(modifier = Modifier.fillMaxSize())
                }
            }
        }

        composeTestRule.onNodeWithText("Сумма по счёту")
            .performTextInput("10")
        composeTestRule.onNodeWithText("Процент чаевых")
            .performTextInput("20")

        val expectedTip = NumberFormat.getCurrencyInstance().format(2)
        composeTestRule.onNodeWithText("Чаевые: $expectedTip").assertExists(
            "No node with this text was found."
        )
    }

    @Test
    fun round_up_switch_rounds_tip() {
        composeTestRule.setContent {
            Lab5Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TipTimeLayout(modifier = Modifier.fillMaxSize())
                }
            }
        }

        composeTestRule.onNodeWithText("Сумма по счёту")
            .performTextInput("10")
        composeTestRule.onNodeWithText("Процент чаевых")
            .performTextInput("15")
        composeTestRule.onNodeWithTag("roundUpSwitch").performClick()

        val expectedTip = NumberFormat.getCurrencyInstance().format(2)
        composeTestRule.onNodeWithText("Чаевые: $expectedTip").assertExists(
            "No node with this text was found."
        )
    }
}
