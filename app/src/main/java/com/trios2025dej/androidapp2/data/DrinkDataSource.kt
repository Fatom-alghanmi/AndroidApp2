package com.trios2025dej.androidapp2.data

import com.trios2025dej.androidapp2.R
import com.trios2025dej.androidapp2.model.Drink

object DrinkDataSource {

    val drinks = listOf(
        Drink(1, "Iced Capp", "Cold coffee blend", 3.99, R.drawable.ic_iced_capp),
        Drink(2, "French Vanilla", "Hot sweet vanilla drink", 2.99, R.drawable.ic_french_vanilla),
        Drink(3, "Latte", "Smooth espresso with milk", 4.29, R.drawable.ic_latte)
    )

    // Add this function so you can find a drink by ID
    fun findById(id: Int): Drink? {
        return drinks.find { it.id == id }
    }
}
