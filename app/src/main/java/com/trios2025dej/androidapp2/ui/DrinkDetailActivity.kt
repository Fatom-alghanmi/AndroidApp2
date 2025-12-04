package com.trios2025dej.androidapp2.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.trios2025dej.androidapp2.data.CartManager
import com.trios2025dej.androidapp2.data.MenuDataSource
import com.trios2025dej.androidapp2.databinding.ActivityDrinkDetailBinding
import com.trios2025dej.androidapp2.model.MenuItem
import com.trios2025dej.androidapp2.model.OrderItem

class DrinkDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDrinkDetailBinding
    private var quantity = 1
    private var size = "Medium"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDrinkDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val itemId = intent.getIntExtra("itemId", -1)
        val menuItem = MenuDataSource.findById(itemId) ?: run {
            finish()
            return
        }

        // Set UI
        binding.ivDrink.setImageResource(menuItem.imageResId)
        binding.tvName.text = menuItem.name
        binding.tvQty.text = quantity.toString()

        updatePrice(menuItem)

        // Quantity buttons
        binding.btnPlus.setOnClickListener {
            quantity++
            binding.tvQty.text = quantity.toString()
            updatePrice(menuItem)
        }

        binding.btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                binding.tvQty.text = quantity.toString()
                updatePrice(menuItem)
            }
        }

        // Show size options only for drinks
        if (menuItem.isDrink) {
            binding.radioGroupSize.visibility = View.VISIBLE
            binding.radioGroupSize.setOnCheckedChangeListener { _, checkedId ->
                size = when (checkedId) {
                    binding.radioSmall.id -> "Small"
                    binding.radioLarge.id -> "Large"
                    else -> "Medium"
                }
                updatePrice(menuItem)
            }
        } else {
            binding.radioGroupSize.visibility = View.GONE
        }

        // Add to cart
        binding.btnAddToOrder.setOnClickListener {
            val orderItem = OrderItem(menuItem, quantity, if (menuItem.isDrink) size else null)

            // Add to cart
            CartManager.addItem(orderItem)

            Toast.makeText(
                this,
                "${orderItem.quantity} ${menuItem.name}${if (menuItem.isDrink) " ($size)" else ""} added to cart",
                Toast.LENGTH_SHORT
            ).show()

            // Go back to main menu
            finish()
        }

    }

    private fun updatePrice(item: MenuItem) {
        val price = if (item.isDrink) {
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
        binding.tvPrice.text = "$${String.format("%.2f", price)}"
    }
}
