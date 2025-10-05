package com.shiksha.foodapp.model

import java.io.Serializable
data class ProductItem(
    val imageResId: Int,
    val title: String,
    val brand: String,
    val rating: String,
    val price: String,
    val description: String
) : Serializable



