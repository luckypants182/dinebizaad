package com.luckypantsstudios.dinebizaad.ui.theme

import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.luckypantsstudios.dinebizaad.R
object AppFonts {
    val TimesNewRoman = FontFamily(
        Font(R.font.times, FontWeight.Normal),
        Font(R.font.timesbd, FontWeight.Bold),
        Font(R.font.timesi, FontWeight.Normal, FontStyle.Italic),
        Font(R.font.timesbi, FontWeight.Bold, FontStyle.Italic)
        )
    val TimesNewRomanNavajo = FontFamily(
        Font(R.font.times_new_roman_navajo, FontWeight.Normal),
        Font(R.font.times_new_roman_navajo_bold, FontWeight.Bold)
    )

    val Verdana = FontFamily(
        Font(R.font.verdana, FontWeight.Normal),
        Font(R.font.verdanab, FontWeight.Bold),
        Font(R.font.verdanai, FontWeight.Normal, FontStyle.Italic),
        Font(R.font.verdanaz, FontWeight.Bold, FontStyle.Italic)
    )
    val VerdanaNavajo = FontFamily(
        Font(R.font.verdana_navajo, FontWeight.Normal)
    )
}