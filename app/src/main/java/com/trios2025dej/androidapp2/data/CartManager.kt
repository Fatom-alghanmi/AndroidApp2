package com.trios2025dej.androidapp2.data

import com.trios2025dej.androidapp2.model.OrderItem

object CartManager {
    val cartItems = mutableListOf<OrderItem>()

    fun addItem(item: OrderItem) {
        cartItems.add(item)
    }

    fun getTotalAmount(): Double {
        return cartItems.sumOf { it.getTotalPrice() }
    }

    fun clearCart() {
        cartItems.clear()
    }
}
