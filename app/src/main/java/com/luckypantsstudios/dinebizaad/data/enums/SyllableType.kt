package com.luckypantsstudios.dinebizaad.data.enums

import android.content.Context
import com.luckypantsstudios.dinebizaad.R

enum class SyllableType {
    SHORT_LOW,
    SHORT_HIGH,
    SHORT_LOW_NASAL,
    SHORT_HIGH_NASAL,
    LONG_LOW,
    LONG_HIGH,
    LONG_LOW_NASAL,
    LONG_HIGH_NASAL,
    SHORT_LOW_WITH_GLOTTAL_STOP,
    SHORT_HIGH_WITH_GLOTTAL_STOP,
    SHORT_LOW_NASAL_WITH_GLOTTAL_STOP,
    SHORT_HIGH_NASAL_WITH_GLOTTAL_STOP,
    LONG_LOW_WITH_GLOTTAL_STOP,
    LONG_HIGH_WITH_GLOTTAL_STOP,
    LONG_LOW_NASAL_WITH_GLOTTAL_STOP,
    LONG_HIGH_NASAL_WITH_GLOTTAL_STOP,
    FALLING_TONE,
    RISING_TONE,
    DIPHTHONGS;

    fun getDisplayName(context: Context): String {
        return when (this) {
            SHORT_LOW -> context.getString(R.string.syllable_type_short_low)
            SHORT_HIGH -> context.getString(R.string.syllable_type_short_high)
            SHORT_LOW_NASAL -> context.getString(R.string.syllable_type_short_low_nasal)
            SHORT_HIGH_NASAL -> context.getString(R.string.syllable_type_short_high_nasal)
            LONG_LOW -> context.getString(R.string.syllable_type_long_low)
            LONG_HIGH -> context.getString(R.string.syllable_type_long_high)
            LONG_LOW_NASAL -> context.getString(R.string.syllable_type_long_low_nasal)
            LONG_HIGH_NASAL -> context.getString(R.string.syllable_type_long_high_nasal)
            SHORT_LOW_WITH_GLOTTAL_STOP -> context.getString(R.string.syllable_type_short_low_with_glottal_stop)
            SHORT_HIGH_WITH_GLOTTAL_STOP -> context.getString(R.string.syllable_type_short_high_with_glottal_stop)
            SHORT_LOW_NASAL_WITH_GLOTTAL_STOP -> context.getString(R.string.syllable_type_short_low_nasal_with_glottal_stop)
            SHORT_HIGH_NASAL_WITH_GLOTTAL_STOP -> context.getString(R.string.syllable_type_short_high_nasal_with_glottal_stop)
            LONG_LOW_WITH_GLOTTAL_STOP -> context.getString(R.string.syllable_type_long_low_with_glottal_stop)
            LONG_HIGH_WITH_GLOTTAL_STOP -> context.getString(R.string.syllable_type_long_high_with_glottal_stop)
            LONG_LOW_NASAL_WITH_GLOTTAL_STOP -> context.getString(R.string.syllable_type_long_low_nasal_with_glottal_stop)
            LONG_HIGH_NASAL_WITH_GLOTTAL_STOP -> context.getString(R.string.syllable_type_long_high_nasal_with_glottal_stop)
            FALLING_TONE -> context.getString(R.string.syllable_type_falling_tone)
            RISING_TONE -> context.getString(R.string.syllable_type_rising_tone)
            DIPHTHONGS -> context.getString(R.string.syllable_type_diphthongs)
        }
    }
}