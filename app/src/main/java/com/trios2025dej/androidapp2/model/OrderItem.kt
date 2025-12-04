package com.trios2025dej.androidapp2.model

data class OrderItem(
    val item: MenuItem,
    val quantity: Int,
    val size: String? = null // size only matters for drinks
) {
    fun getTotalPrice(): Double {
        return if (item.isDrink && size != null) {
            val multiplier = when (size) {
                "Small" -> 1.0
                "Medium" -> 1.2
                "Large" -> 1.5
                else -> 1.0
            }
            item.price * multiplier * quantity
        } else {
            item.price * quantity
        }
    }
}
