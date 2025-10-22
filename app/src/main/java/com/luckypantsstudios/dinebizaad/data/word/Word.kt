package com.luckypantsstudios.dinebizaad.data.word

data class Word (
    val id: Int,
    val word: String,
    val navajoWord: String,
    val navajoSound: Int? = null
)
