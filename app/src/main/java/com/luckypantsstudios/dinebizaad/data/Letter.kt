package com.luckypantsstudios.dinebizaad.data

data class Letter(
    val id: Int,
    val navajoLetter: String,
    val maleVoice: Int? = null,
    val femaleVoice: Int? = null,
    val letterType: LetterType
)