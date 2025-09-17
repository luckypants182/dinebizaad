package com.luckypantsstudios.dinebizaad.data

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.luckypantsstudios.dinebizaad.R

object CategoryDataProvider {
    @Composable
    fun getCategories() = listOf(
        Category(1, stringResource(R.string.category_alphabets)),
        Category(2, stringResource(R.string.category_consonants)),
        Category(3, stringResource(R.string.category_vowels)),
        Category(4, stringResource(R.string.category_numbers)),
        Category(5, stringResource(R.string.category_colors))
    )
}