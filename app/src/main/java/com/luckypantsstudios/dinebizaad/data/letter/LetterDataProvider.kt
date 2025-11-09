package com.luckypantsstudios.dinebizaad.data.letter

import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.data.enums.LetterType
import com.luckypantsstudios.dinebizaad.data.enums.SyllableType

object LetterDataProvider {
    fun getAlphabets() = listOf(
        Letter(1, "a", letterType = LetterType.VOWEL, navajoSound = R.raw.letter_a_sound),
        Letter(2, "b", letterType = LetterType.CONSONANT),
        Letter(3, "ch", letterType = LetterType.CONSONANT),
        Letter(4, "ch'", letterType = LetterType.CONSONANT),
        Letter(5, "d", letterType = LetterType.CONSONANT),
        Letter(6, "dl", letterType = LetterType.CONSONANT),
        Letter(7, "dz", letterType = LetterType.CONSONANT),
        Letter(8, "e", letterType = LetterType.VOWEL),
        Letter(9, "g", letterType = LetterType.CONSONANT),
        Letter(10, "gh", letterType = LetterType.CONSONANT),
        Letter(11, "h", letterType = LetterType.CONSONANT),
        Letter(12, "hw", letterType = LetterType.CONSONANT),
        Letter(13, "i", letterType = LetterType.VOWEL),
        Letter(14, "j", letterType = LetterType.CONSONANT),
        Letter(15, "k", letterType = LetterType.CONSONANT),
        Letter(16, "k'", letterType = LetterType.CONSONANT),
        Letter(17, "kw", letterType = LetterType.CONSONANT),
        Letter(18, "l", letterType = LetterType.CONSONANT),
        Letter(19, "[", letterType = LetterType.CONSONANT),
        Letter(20, "m", letterType = LetterType.CONSONANT),
        Letter(21, "n", letterType = LetterType.CONSONANT),
        Letter(22, "o", letterType = LetterType.VOWEL),
        Letter(23, "s", letterType = LetterType.CONSONANT),
        Letter(24, "sh", letterType = LetterType.CONSONANT),
        Letter(25, "t", letterType = LetterType.CONSONANT),
        Letter(26, "t'", letterType = LetterType.CONSONANT),
        Letter(27, "t[", letterType = LetterType.CONSONANT),
        Letter(28, "t['", letterType = LetterType.CONSONANT),
        Letter(29, "ts", letterType = LetterType.CONSONANT),
        Letter(30, "ts'", letterType = LetterType.CONSONANT),
        Letter(31, "w", letterType = LetterType.CONSONANT),
        Letter(32, "x", letterType = LetterType.CONSONANT),
        Letter(33, "y", letterType = LetterType.CONSONANT),
        Letter(34, "z", letterType = LetterType.CONSONANT),
        Letter(35, "zh", letterType = LetterType.CONSONANT)
    )

    fun getConsonants() = listOf(
        Letter(1, "b", "b11h", "bread", letterType = LetterType.CONSONANT),
        Letter(2, "ch", "chizh", "wood", letterType = LetterType.CONSONANT),
        Letter(3, "ch'", "ch'il", "plant", letterType = LetterType.CONSONANT),
        Letter(4, "d", "dib4", "sheep", letterType = LetterType.CONSONANT),
        Letter(5, "dl", "dl=='", "beaver", letterType = LetterType.CONSONANT),
        Letter(6, "dz", "dz44h", "elk", letterType = LetterType.CONSONANT),
        Letter(7, "g", "gah", "rabbit", letterType = LetterType.CONSONANT),
        Letter(8, "gh", "gh22j8'", "october", letterType = LetterType.CONSONANT),
        Letter(9, "h", "hastiin", "man", letterType = LetterType.CONSONANT),
        Letter(10, "hw", "ahw44h", "coffee", letterType = LetterType.CONSONANT),
        Letter(11, "j", "joo[", "ball", letterType = LetterType.CONSONANT),
        Letter(12, "k", "k4", "shoes", letterType = LetterType.CONSONANT),
        Letter(13, "k'", "k'aa'", "arrow", letterType = LetterType.CONSONANT),
        Letter(14, "kw", "d7kw77", "how many?", letterType = LetterType.CONSONANT),
        Letter(15, "l", "l1jish", "gloves", letterType = LetterType.CONSONANT),
        Letter(16, "[", "[99'", "horse", letterType = LetterType.CONSONANT),
        Letter(17, "m", "m0s7", "cat", letterType = LetterType.CONSONANT),
        Letter(18, "n", "naad33'", "corn", letterType = LetterType.CONSONANT),
        Letter(19, "]", letterType = LetterType.CONSONANT),
        Letter(20, "s", "sis", "belt", letterType = LetterType.CONSONANT),
        Letter(21, "sh", "shash", "bear", letterType = LetterType.CONSONANT),
        Letter(22, "t", "t0", "water", letterType = LetterType.CONSONANT),
        Letter(23, "t'", "at'44d", "girl",letterType = LetterType.CONSONANT),
        Letter(24, "t[", "t[ah", "lotion", letterType = LetterType.CONSONANT),
        Letter(25, "t['", "t['7z7", "goat", letterType = LetterType.CONSONANT),
        Letter(26, "ts", "tsin", "stick", letterType = LetterType.CONSONANT),
        Letter(27, "ts'", "ts'aa'", "Navajo Basket", letterType = LetterType.CONSONANT),
        Letter(28, "w", "wah", "oops", letterType = LetterType.CONSONANT),
        Letter(29, "y", "y4ego", "try hard", letterType = LetterType.CONSONANT),
        Letter(30, "z", "z44'", "old", letterType = LetterType.CONSONANT),
        Letter(31, "zh", "nizh0n7", "beautiful", letterType = LetterType.CONSONANT),
        Letter(32,"'", "'aw44'", "baby", LetterType.CONSONANT)

    )

    fun getVowels() = listOf(
        // short low
        Letter(1, "a", "ats1", "eagle", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW, navajoSound = R.raw.letter_a_sound),
        Letter(2, "e", "'e'e'aah", "west", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW),
        Letter(3, "i", "dzi[", "mountain", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW),
        Letter(4, "o", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW),

        // short high
        Letter(5, "1", "shim1", "my mother", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_HIGH),
        Letter(6, "4", "k4yah", "land", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_HIGH),
        Letter(7, "7", "m0s7", "cat", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_HIGH),
        Letter(8, "0", "t0", "water", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_HIGH),

        // short low nasal
        Letter(9, "2", "l2'7di", "many times", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW_NASAL),
        Letter(10, "5", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW_NASAL),
        Letter(11, "8", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW_NASAL),
        Letter(12, "-", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW_NASAL),

        // short high nasal
        Letter(13, "3", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_HIGH_NASAL),
        Letter(14, "6", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_HIGH_NASAL),
        Letter(15, "9", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_HIGH_NASAL),
        Letter(16, "=", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_HIGH_NASAL),

        // long low
        Letter(17, "aa", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW),
        Letter(18, "ee", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW),
        Letter(19, "ii", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW),
        Letter(20, "oo", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW),

        // long high
        Letter(21, "11", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_HIGH),
        Letter(22, "44", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_HIGH),
        Letter(23, "77", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_HIGH),
        Letter(24, "00", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_HIGH),

        // long low nasal
        Letter(25, "22", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW_NASAL),
        Letter(26, "55", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW_NASAL),
        Letter(27, "88", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW_NASAL),
        Letter(28, "--", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW_NASAL),

        // long high nasal
        Letter(29, "33", navajoWord = "naad33'", englishWord = "corn", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_HIGH_NASAL),
        Letter(30, "66", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_HIGH_NASAL),
        Letter(31, "99", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_HIGH_NASAL),
        Letter(32, "==", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_HIGH_NASAL),

        // short low with glottal stop
        Letter(33, "a'", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW_WITH_GLOTTAL_STOP),
        Letter(34, "e'", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW_WITH_GLOTTAL_STOP),
        Letter(35, "i'", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW_WITH_GLOTTAL_STOP),
        Letter(36, "o'", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW_WITH_GLOTTAL_STOP),

        // short high with glottal stop
        Letter(37, "1'", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_HIGH_WITH_GLOTTAL_STOP),
        Letter(38, "4'", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_HIGH_WITH_GLOTTAL_STOP),
        Letter(39, "7'", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_HIGH_WITH_GLOTTAL_STOP),
        Letter(40, "0'", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_HIGH_WITH_GLOTTAL_STOP),

        // short low nasal with glottal stop
        Letter(41, "2'", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW_NASAL_WITH_GLOTTAL_STOP),
        Letter(42, "5'", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW_NASAL_WITH_GLOTTAL_STOP),
        Letter(43, "8'", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW_NASAL_WITH_GLOTTAL_STOP),
        Letter(44, "-'", letterType = LetterType.VOWEL, syllableType = SyllableType.SHORT_LOW_NASAL_WITH_GLOTTAL_STOP),

        // long low with glottal stop
        Letter(45, "aa'", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW_WITH_GLOTTAL_STOP),
        Letter(46, "ee'", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW_WITH_GLOTTAL_STOP),
        Letter(47, "ii'", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW_WITH_GLOTTAL_STOP),
        Letter(48, "oo'", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW_WITH_GLOTTAL_STOP),

        // long high with glottal stop
        Letter(49, "11'", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_HIGH_WITH_GLOTTAL_STOP),
        Letter(50, "44'", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_HIGH_WITH_GLOTTAL_STOP),
        Letter(51, "77'", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_HIGH_WITH_GLOTTAL_STOP),
        Letter(52, "00'", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_HIGH_WITH_GLOTTAL_STOP),

        // long low nasal with glottal stop
        Letter(53, "22'", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW_NASAL_WITH_GLOTTAL_STOP),
        Letter(54, "55'", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW_NASAL_WITH_GLOTTAL_STOP),
        Letter(55, "88'", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW_NASAL_WITH_GLOTTAL_STOP),
        Letter(56, "--'", letterType = LetterType.VOWEL, syllableType = SyllableType.LONG_LOW_NASAL_WITH_GLOTTAL_STOP),

        // falling tone
        Letter(57, "1a", letterType = LetterType.VOWEL, syllableType = SyllableType.FALLING_TONE),
        Letter(58, "4e", letterType = LetterType.VOWEL, syllableType = SyllableType.FALLING_TONE),
        Letter(59, "7i", letterType = LetterType.VOWEL, syllableType = SyllableType.FALLING_TONE),
        Letter(60, "0o", letterType = LetterType.VOWEL, syllableType = SyllableType.FALLING_TONE),

        // rising tone
        Letter(61, "a1", letterType = LetterType.VOWEL, syllableType = SyllableType.RISING_TONE),
        Letter(62, "e4", letterType = LetterType.VOWEL, syllableType = SyllableType.RISING_TONE),
        Letter(63, "i7", letterType = LetterType.VOWEL, syllableType = SyllableType.RISING_TONE),
        Letter(64, "o0", letterType = LetterType.VOWEL, syllableType = SyllableType.RISING_TONE),

        // diphthongs
        Letter(65, "ai", letterType = LetterType.VOWEL, syllableType = SyllableType.DIPHTHONGS),
        Letter(66, "ei", letterType = LetterType.VOWEL, syllableType = SyllableType.DIPHTHONGS),
        Letter(67, "oi", letterType = LetterType.VOWEL, syllableType = SyllableType.DIPHTHONGS),
        Letter(68, "ao", letterType = LetterType.VOWEL, syllableType = SyllableType.DIPHTHONGS),
    )
}