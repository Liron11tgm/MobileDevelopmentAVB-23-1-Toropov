package com.example.lab6.model

import androidx.annotation.StringRes
import com.example.lab6.R

/**
 * A data class representing one day in the 30 Days of Compose app.
 */
data class DayTip(
    val day: Int,
    @StringRes val tip: Int
)

val thirtyDaysTips = listOf(
    DayTip(1, R.string.tip1),
    DayTip(2, R.string.tip2),
    DayTip(3, R.string.tip3),
    DayTip(4, R.string.tip4),
    DayTip(5, R.string.tip5),
    DayTip(6, R.string.tip6),
    DayTip(7, R.string.tip7),
    DayTip(8, R.string.tip8),
    DayTip(9, R.string.tip9),
    DayTip(10, R.string.tip10),
    DayTip(11, R.string.tip11),
    DayTip(12, R.string.tip12),
    DayTip(13, R.string.tip13),
    DayTip(14, R.string.tip14),
    DayTip(15, R.string.tip15),
    DayTip(16, R.string.tip16),
    DayTip(17, R.string.tip17),
    DayTip(18, R.string.tip18),
    DayTip(19, R.string.tip19),
    DayTip(20, R.string.tip20),
    DayTip(21, R.string.tip21),
    DayTip(22, R.string.tip22),
    DayTip(23, R.string.tip23),
    DayTip(24, R.string.tip24),
    DayTip(25, R.string.tip25),
    DayTip(26, R.string.tip26),
    DayTip(27, R.string.tip27),
    DayTip(28, R.string.tip28),
    DayTip(29, R.string.tip29),
    DayTip(30, R.string.tip30)
)
