package com.example.lab6.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/**
 * A data class to represent a course topic shown in the Courses grid.
 */
data class Topic(
    @StringRes val name: Int,
    val availableCourses: Int,
    @DrawableRes val imageRes: Int
)
