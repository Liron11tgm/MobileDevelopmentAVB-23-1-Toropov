package com.example.lab6

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.lab6.ui.theme.Lab6Theme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class Unit3UITests {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun affirmations_displaysFirstAffirmation() {
        composeTestRule.setContent {
            Lab6Theme {
                AffirmationsApp()
            }
        }
        composeTestRule.onNodeWithText("I am strong.").assertExists()
    }

    @Test
    fun superheroes_displaysHeroName() {
        composeTestRule.setContent {
            Lab6Theme {
                HeroesScreen()
            }
        }
        composeTestRule.onNodeWithText("Nick the Night and Day").assertExists()
    }

    @Test
    fun woof_expandsCardToShowAboutSection() {
        composeTestRule.setContent {
            Lab6Theme {
                WoofApp()
            }
        }
        composeTestRule.onNodeWithText("Koda").assertExists()
        composeTestRule.onNodeWithText("About:").assertDoesNotExist()
        composeTestRule.onAllNodesWithContentDescription("See more or less information about a dog.")[0]
            .performClick()
        composeTestRule.onNodeWithText("About:").assertExists()
    }

    @Test
    fun courses_displaysTopicAndCourseCount() {
        composeTestRule.setContent {
            Lab6Theme {
                CoursesApp()
            }
        }
        composeTestRule.onNodeWithText("Courses").assertExists()
        composeTestRule.onNodeWithText("Architecture").assertExists()
        composeTestRule.onNodeWithText("58 courses").assertExists()
    }

    @Test
    fun thirtyDays_displaysTitleAndDayLabel() {
        composeTestRule.setContent {
            Lab6Theme {
                ThirtyDaysApp()
            }
        }
        composeTestRule.onNodeWithText("30 Days of Compose").assertExists()
        composeTestRule.onNodeWithText("Day 1").assertExists()
    }
}
