package com.luckypantsstudios.dinebizaad.data.letter

import androidx.annotation.DrawableRes
import androidx.annotation.RawRes
import com.luckypantsstudios.dinebizaad.data.enums.LetterType
import com.luckypantsstudios.dinebizaad.data.enums.SyllableType

data class Letter(
    val id: Int,
    val navajoLetter: String,
    val navajoWord: String? = null,
    val englishWord: String? = null,
    val letterType: LetterType? = null,
    val syllableType: SyllableType? = null,
    @RawRes val navajoSound: Int? = null,
    @DrawableRes val imageResource: Int? = null
) {
    init {
        require(navajoLetter.isNotBlank()) { "Navajo letter cannot be blank." }
    }
}