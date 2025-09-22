package com.luckypantsstudios.dinebizaad.data

import androidx.annotation.DrawableRes

data class Category(
    val id: Int,
    val title: String,
    val description: String? = null,
    val iconString: String? = null,
    @DrawableRes val iconResource: Int? = null
)