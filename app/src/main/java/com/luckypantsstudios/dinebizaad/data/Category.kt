package com.luckypantsstudios.dinebizaad.data

data class Category(
    val id: Int,
    val title: String,
    val description: String? = null,
    val iconResource: Int? = null
)