package com.luckypantsstudios.dinebizaad.data.category

import androidx.annotation.DrawableRes
import com.luckypantsstudios.dinebizaad.data.enums.CategoryType

data class Category(
    val categoryType: CategoryType,
    val title: String,
    val description: String? = null,
    val iconString: String? = null,
    @DrawableRes val iconResource: Int? = null
)