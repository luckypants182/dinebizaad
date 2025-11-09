package com.luckypantsstudios.dinebizaad.data.category

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.data.enums.CategoryType
import com.luckypantsstudios.dinebizaad.data.enums.SectionType

object CategoryDataProvider {
    @Composable
    fun getCategories() = listOf(
        // Alphabets and Sounds Section
        Category(
            categoryType = CategoryType.SOUNDS_INTRODUCTION,
            title = stringResource(R.string.category_introduction_navajo_sound),
            section = SectionType.AlphabetsAndSounds,
            iconResource = R.drawable.quick_reference_24
        ),
        Category(
            categoryType = CategoryType.ALPHABETS,
            title = stringResource(R.string.category_alphabets),
            section = SectionType.AlphabetsAndSounds,
            iconString = stringResource(R.string.category_alphabets_icon)
        ),
        Category(
            categoryType = CategoryType.CONSONANTS,
            title = stringResource(R.string.category_consonants),
            section = SectionType.AlphabetsAndSounds,
            iconString = stringResource(R.string.category_consonants_icon)
        ),
        Category(
            categoryType = CategoryType.VOWELS,
            title = stringResource(R.string.category_vowels),
            section = SectionType.AlphabetsAndSounds,
            iconString = stringResource(R.string.category_vowels_icon)
        ),
        Category(
            categoryType = CategoryType.SOUNDS_REVIEW,
            title = stringResource(R.string.category_review),
            section = SectionType.AlphabetsAndSounds,
            iconResource = R.drawable.fact_check_24
        ),
        Category(
            categoryType = CategoryType.SOUNDS_QUIZ,
            title = stringResource(R.string.category_quiz),
            section = SectionType.AlphabetsAndSounds,
            iconResource = R.drawable.quiz_24
        ),
        // Numbers and Counting Section
        Category(
            categoryType = CategoryType.NUMBERS,
            title = stringResource(R.string.category_numbers),
            section = SectionType.NumbersAndCounting,
            iconString = stringResource(R.string.category_numbers_icon)
        ),
        Category(
            categoryType = CategoryType.MONEY,
            title = stringResource(R.string.category_money),
            section = SectionType.NumbersAndCounting,
            iconResource = R.drawable.payments_24
        ),
        Category(
            categoryType = CategoryType.NUMBERS_MONEY_REVIEW,
            title = stringResource(R.string.category_review),
            section = SectionType.NumbersAndCounting,
            iconResource = R.drawable.fact_check_24
        ),
        Category(
            categoryType = CategoryType.NUMBERS_MONEY_QUIZ,
            title = stringResource(R.string.category_quiz),
            section = SectionType.NumbersAndCounting,
            iconResource = R.drawable.quiz_24
        ),
        // Colors and Shapes Section
        Category(
            categoryType = CategoryType.COLORS,
            title = stringResource(R.string.category_colors),
            section = SectionType.ColorsAndShapes,
            iconResource = R.drawable.palette_24
        ),
        Category(
            categoryType = CategoryType.SHAPES,
            title = stringResource(R.string.category_shapes),
            section = SectionType.ColorsAndShapes,
            iconResource = R.drawable.category_24
        ),
        Category(
            categoryType = CategoryType.COLORS_SHAPES_REVIEW,
            title = stringResource(R.string.category_review),
            section = SectionType.ColorsAndShapes,
            iconResource = R.drawable.fact_check_24
        ),
        Category(
            categoryType = CategoryType.COLORS_SHAPES_QUIZ,
            title = stringResource(R.string.category_quiz),
            section = SectionType.ColorsAndShapes,
            iconResource = R.drawable.quiz_24
        )
    )
}