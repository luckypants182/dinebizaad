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
        Letter(21, "n", null, null, LetterType.CONSONANT),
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
        Letter(33, "y", null, null, LetterType.CONSONANT),
        Letter(34, "z", null, null, LetterType.CONSONANT),
        Letter(35, "zh", null, null, LetterType.CONSONANT)
    )

    fun getConsonants() = listOf(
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
        Letter(21, "n", null, null, LetterType.CONSONANT),
        Letter(22, "]", null, null, LetterType.CONSONANT),
        Letter(23, "o", null, null, LetterType.VOWEL),
        Letter(24, "s", null, null, LetterType.CONSONANT),
        Letter(25, "sh", null, null, LetterType.CONSONANT),
        Letter(26, "t", null, null, LetterType.CONSONANT),
        Letter(27, "t'", null, null, LetterType.CONSONANT),
        Letter(28, "t[", null, null, LetterType.CONSONANT),
        Letter(29, "t['", null, null, LetterType.CONSONANT),
        Letter(30, "ts", null, null, LetterType.CONSONANT),
        Letter(31, "ts'", null, null, LetterType.CONSONANT),
        Letter(32, "w", null, null, LetterType.CONSONANT),
        Letter(33, "x", null, null, LetterType.CONSONANT),
        Letter(34, "y", null, null, LetterType.CONSONANT),
        Letter(35, "z", null, null, LetterType.CONSONANT),
        Letter(36, "zh", null, null, LetterType.CONSONANT)
    )

    fun getVowels() = listOf(
        // short low
        Letter(1, "a", null, R.raw.letter_a_sound, LetterType.VOWEL),
        Letter(2, "e", null, null, LetterType.VOWEL),
        Letter(3, "i", null, null, LetterType.VOWEL),
        Letter(4, "o", null, null, LetterType.VOWEL),

        // short high
        Letter(5, "1", null, null, LetterType.VOWEL),
        Letter(6, "4", null, null, LetterType.VOWEL),
        Letter(7, "7", null, null, LetterType.VOWEL),
        Letter(8, "0", null, null, LetterType.VOWEL),

        // short low nasal
        Letter(9, "2", null, null, LetterType.VOWEL),
        Letter(10, "5", null, null, LetterType.VOWEL),
        Letter(11, "8", null, null, LetterType.VOWEL),
        Letter(12, "-", null, null, LetterType.VOWEL),

        // short high nasal
        Letter(13, "3", null, null, LetterType.VOWEL),
        Letter(14, "6", null, null, LetterType.VOWEL),
        Letter(15, "9", null, null, LetterType.VOWEL),
        Letter(16, "=", null, null, LetterType.VOWEL),

        // long low
        Letter(17, "aa", null, null, LetterType.VOWEL),
        Letter(18, "ee", null, null, LetterType.VOWEL),
        Letter(19, "ii", null, null, LetterType.VOWEL),
        Letter(20, "oo", null, null, LetterType.VOWEL),

        // long high
        Letter(21, "11", null, null, LetterType.VOWEL),
        Letter(22, "44", null, null, LetterType.VOWEL),
        Letter(23, "77", null, null, LetterType.VOWEL),
        Letter(24, "00", null, null, LetterType.VOWEL),

        // long low nasal
        Letter(25, "22", null, null, LetterType.VOWEL),
        Letter(26, "55", null, null, LetterType.VOWEL),
        Letter(27, "88", null, null, LetterType.VOWEL),
        Letter(28, "--", null, null, LetterType.VOWEL),

        // long high nasal
        Letter(29, "33", null, null, LetterType.VOWEL),
        Letter(30, "66", null, null, LetterType.VOWEL),
        Letter(31, "99", null, null, LetterType.VOWEL),
        Letter(32, "==", null, null, LetterType.VOWEL),

        // short low with glottal stop
        Letter(33, "a'", null, null, LetterType.VOWEL),
        Letter(34, "e'", null, null, LetterType.VOWEL),
        Letter(35, "i'", null, null, LetterType.VOWEL),
        Letter(36, "o'", null, null, LetterType.VOWEL),

        // short high with glottal stop
        Letter(37, "1'", null, null, LetterType.VOWEL),
        Letter(38, "4'", null, null, LetterType.VOWEL),
        Letter(39, "7'", null, null, LetterType.VOWEL),
        Letter(40, "0'", null, null, LetterType.VOWEL),

        // short low nasal with glottal stop
        Letter(41, "2'", null, null, LetterType.VOWEL),
        Letter(42, "5'", null, null, LetterType.VOWEL),
        Letter(43, "8'", null, null, LetterType.VOWEL),
        Letter(44, "-'", null, null, LetterType.VOWEL),

        // long low with glottal stop
        Letter(45, "aa'", null, null, LetterType.VOWEL),
        Letter(46, "ee'", null, null, LetterType.VOWEL),
        Letter(47, "ii'", null, null, LetterType.VOWEL),
        Letter(48, "oo'", null, null, LetterType.VOWEL),

        // long high with glottal stop
        Letter(49, "11'", null, null, LetterType.VOWEL),
        Letter(50, "44'", null, null, LetterType.VOWEL),
        Letter(51, "77'", null, null, LetterType.VOWEL),
        Letter(52, "00'", null, null, LetterType.VOWEL),

        // long low nasal with glottal stop
        Letter(53, "22'", null, null, LetterType.VOWEL),
        Letter(54, "55'", null, null, LetterType.VOWEL),
        Letter(55, "88'", null, null, LetterType.VOWEL),
        Letter(56, "--'", null, null, LetterType.VOWEL),

        // falling tone
        Letter(57, "1a", null, null, LetterType.VOWEL),
        Letter(58, "4e", null, null, LetterType.VOWEL),
        Letter(59, "7i", null, null, LetterType.VOWEL),
        Letter(60, "0o", null, null, LetterType.VOWEL),

        // rising tone
        Letter(61, "a1", null, null, LetterType.VOWEL),
        Letter(62, "e4", null, null, LetterType.VOWEL),
        Letter(63, "i7", null, null, LetterType.VOWEL),
        Letter(64, "o0", null, null, LetterType.VOWEL),
    )
}