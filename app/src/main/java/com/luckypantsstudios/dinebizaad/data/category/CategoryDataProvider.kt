package com.luckypantsstudios.dinebizaad.data.category

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.luckypantsstudios.dinebizaad.R
import com.luckypantsstudios.dinebizaad.data.enums.CategoryType

object CategoryDataProvider {
    @Composable
    fun getCategories() = listOf(
        Category(
            CategoryType.ALPHABETS,
            stringResource(R.string.category_alphabets),
            iconString = stringResource(R.string.category_alphabets_icon)
        ),
        Category(
            CategoryType.CONSONANTS,
            stringResource(R.string.category_consonants),
            iconString = stringResource(R.string.category_consonants_icon)
        ),
        Category(
            CategoryType.VOWELS,
            stringResource(R.string.category_vowels),
            iconString = stringResource(R.string.category_vowels_icon)
        ),
        Category(
            CategoryType.FLASHCARDS,
            stringResource(R.string.category_flashcards),
            iconResource = R.drawable.lightning_bolt
        ),
        Category(
            CategoryType.NUMBERS,
            stringResource(R.string.category_numbers),
            iconString = stringResource(R.string.category_numbers_icon)
        ),
        Category(
            CategoryType.COLORS,
            stringResource(R.string.category_colors),
            iconResource = R.drawable.outline_colors_24
        )
    )
}