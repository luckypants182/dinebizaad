package com.luckypantsstudios.dinebizaad.data

import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.data.enums.LetterType
object LetterDataProvider {
    fun getAlphabets() = listOf(
        Letter(1, "a", null, R.raw.letter_a_sound, LetterType.VOWEL),
        Letter(2, "b", null, null, LetterType.CONSONANT),
        Letter(3, "ch", null, null, LetterType.CONSONANT),
        Letter(4, "ch'", null, null, LetterType.CONSONANT),
        Letter(5, "d", null, null, LetterType.CONSONANT),
        Letter(6, "dl", null, null, LetterType.CONSONANT),
        Letter(7, "dz", null, null, LetterType.CONSONANT),
        Letter(8, "e", null, null, LetterType.VOWEL),
        Letter(9, "g", null, null, LetterType.CONSONANT),
        Letter(10, "gh", null, null, LetterType.CONSONANT),
        Letter(11, "h", null, null, LetterType.CONSONANT),
        Letter(12, "hw", null, null, LetterType.CONSONANT),
        Letter(13, "i", null, null, LetterType.VOWEL),
        Letter(14, "j", null, null, LetterType.CONSONANT),
        Letter(15, "k", null, null, LetterType.CONSONANT),
        Letter(16, "k'", null, null, LetterType.CONSONANT),
        Letter(17, "kw", null, null, LetterType.CONSONANT),
        Letter(18, "l", null, null, LetterType.CONSONANT),
        Letter(19, "[", null, null, LetterType.CONSONANT),
        Letter(20, "m", null, null, LetterType.CONSONANT),
        Letter(21, "n", null, null, LetterType.CONSONANT), // might need to add another n letter
        Letter(22, "o", null, null, LetterType.VOWEL),
        Letter(23, "s", null, null, LetterType.CONSONANT),
        Letter(24, "sh", null, null, LetterType.CONSONANT),
        Letter(25, "t", null, null, LetterType.CONSONANT),
        Letter(26, "t'", null, null, LetterType.CONSONANT),
        Letter(27, "t[", null, null, LetterType.CONSONANT),
        Letter(28, "t['", null, null, LetterType.CONSONANT),
        Letter(29, "ts", null, null, LetterType.CONSONANT),
        Letter(30, "ts'", null, null, LetterType.CONSONANT),
        Letter(31, "w", null, null, LetterType.CONSONANT),
        Letter(32, "x", null, null, LetterType.CONSONANT),
        Letter(33, "y", null, null, LetterType.VOWEL),
        Letter(34, "z", null, null, LetterType.CONSONANT),
        Letter(35, "zh", null, null, LetterType.CONSONANT)
    )

    fun getConsonants() = getAlphabets().filter { it.letterType == LetterType.CONSONANT }
}