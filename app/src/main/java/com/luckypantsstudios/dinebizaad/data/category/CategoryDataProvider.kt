package com.luckypantsstudios.dinebizaad.data.category

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.data.enums.CategoryType
import com.luckypantsstudios.dinebizaad.data.enums.SectionType

object CategoryDataProvider {
    @Composable
    fun getCategories() = listOf(
        Category(
            categoryType = CategoryType.ALPHABETS,
            title = stringResource(R.string.category_alphabets),
            section = SectionType.Pronunciation,
            iconString = stringResource(R.string.category_alphabets_icon)
        ),
        Category(
            categoryType = CategoryType.CONSONANTS,
            title = stringResource(R.string.category_consonants),
            section = SectionType.Pronunciation,
            iconString = stringResource(R.string.category_consonants_icon)
        ),
        Category(
            categoryType = CategoryType.VOWELS,
            title = stringResource(R.string.category_vowels),
            section = SectionType.Pronunciation,
            iconString = stringResource(R.string.category_vowels_icon)
        ),
        Category(
            categoryType = CategoryType.FLASHCARDS,
            title = stringResource(R.string.category_flashcards),
            section = SectionType.Pronunciation,
            iconResource = R.drawable.lightning_bolt
        ),
        Category(
            categoryType = CategoryType.NUMBERS,
            title = stringResource(R.string.category_numbers),
            section = SectionType.NumbersAndCounting,
            iconString = stringResource(R.string.category_numbers_icon)
        ),
        Category(
            categoryType = CategoryType.COLORS,
            title = stringResource(R.string.category_colors),
            section = SectionType.ColorsAndShapes,
            iconResource = R.drawable.outline_colors_24
        )
    )
}