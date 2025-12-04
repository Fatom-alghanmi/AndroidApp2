package com.trios2025dej.androidapp2.model

import com.trios2025dej.androidapp2.model.Drink

data class OrderItem(
    val drink: Drink,
    val quantity: Int,
    val size: String
) {
    fun getTotalPrice() = drink.price * quantity
}
