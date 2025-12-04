package com.trios2025dej.androidapp2.model

data class MenuItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val imageResId: Int,
    val isDrink: Boolean = true // food items will set false
)
