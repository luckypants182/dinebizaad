package com.luckypantsstudios.dinebizaad.data.letter

import androidx.annotation.DrawableRes
import com.luckypantsstudios.dinebizaad.data.enums.LetterType

data class Letter(
    val id: Int,
    val navajoLetter: String,
    val maleVoice: Int? = null,
    val femaleVoice: Int? = null,
    val letterType: LetterType,
    val navajoWord: String? = null,
    val englishWord: String? = null,
    @DrawableRes val imageResource: Int? = null
)