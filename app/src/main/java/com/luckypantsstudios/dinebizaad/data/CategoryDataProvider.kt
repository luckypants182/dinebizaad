package com.luckypantsstudios.dinebizaad.data

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.luckypantsstudios.dinebizaad.R

object CategoryDataProvider {
    @Composable
    fun getCategories() = listOf(
        Category(
            1,
            stringResource(R.string.category_alphabets),
            iconString = stringResource(R.string.category_alphabets_icon)
        ),
        Category(
            2,
            stringResource(R.string.category_consonants),
            iconString = stringResource(R.string.category_consonants_icon)
        ),
        Category(
            3,
            stringResource(R.string.category_vowels),
            iconString = stringResource(R.string.category_vowels_icon)
        ),
        Category(
            4,
            stringResource(R.string.category_numbers),
            iconString = stringResource(R.string.category_numbers_icon)
        ),
        Category(
            5,
            stringResource(R.string.category_colors),
            iconResource = R.drawable.outline_colors_24
        )
    )
}