package com.trios2025dej.androidapp2.data

import com.trios2025dej.androidapp2.R
import com.trios2025dej.androidapp2.model.MenuItem

object MenuDataSource {

    val menuItems = listOf(
        MenuItem(1, "Iced Capp", "Cold coffee blend", 3.99, R.drawable.ic_iced_capp, true),
        MenuItem(2, "French Vanilla", "Hot sweet vanilla drink", 2.99, R.drawable.ic_french_vanilla, true),
        MenuItem(3, "Latte", "Smooth espresso with milk", 4.29, R.drawable.ic_latte, true),
        MenuItem(4, "Croissant", "Buttery flaky pastry", 2.50, R.drawable.ic_croissant, false),
        MenuItem(5, "Sandwich", "Ham & cheese sandwich", 5.99, R.drawable.ic_sandwich, false)
    )

    fun findById(id: Int): MenuItem? = menuItems.find { it.id == id }
}
