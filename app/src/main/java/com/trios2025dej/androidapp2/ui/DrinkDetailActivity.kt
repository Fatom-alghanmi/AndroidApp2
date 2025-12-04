package com.trios2025dej.androidapp2.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.trios2025dej.androidapp2.data.DrinkDataSource
import com.trios2025dej.androidapp2.databinding.ActivityDrinkDetailBinding
import com.trios2025dej.androidapp2.model.OrderItem
import com.trios2025dej.androidapp2.model.Drink

class DrinkDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDrinkDetailBinding
    private var quantity = 1
    private var size = "Medium"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDrinkDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val drinkId = intent.getIntExtra("drinkId", -1)
        val drink = DrinkDataSource.findById(drinkId) ?: run {
            finish()
            return
        }

        binding.ivDrink.setImageResource(drink.imageResId)
        binding.tvName.text = drink.name
        binding.tvPrice.text = "$${String.format("%.2f", drink.price)}"

        // Quantity buttons
        binding.btnPlus.setOnClickListener {
            quantity++
            binding.tvQty.text = quantity.toString()
        }

        binding.btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                binding.tvQty.text = quantity.toString()
            }
        }

        // Size selection
        binding.radioGroupSize.setOnCheckedChangeListener { _, checkedId ->
            size = when (checkedId) {
                binding.radioSmall.id -> "Small"
                binding.radioLarge.id -> "Large"
                else -> "Medium"
            }

            // Update price based on size
            val newPrice = when (size) {
                "Small" -> drink.price * 0.8    // 20% discount
                "Medium" -> drink.price
                "Large" -> drink.price * 1.2    // 20% increase
                else -> drink.price
            }
            binding.tvPrice.text = "$${String.format("%.2f", newPrice)}"
        }

        // Add to order
        binding.btnAddToOrder.setOnClickListener {
            val price = when (size) {
                "Small" -> drink.price * 0.8
                "Medium" -> drink.price
                "Large" -> drink.price * 1.2
                else -> drink.price
            }

            val item = OrderItem(drink, quantity, size)

            Toast.makeText(this, "${item.quantity} ${item.drink.name} ($size) added to cart", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, OrderSummaryActivity::class.java).apply {
                putExtra("name", item.drink.name)
                putExtra("qty", item.quantity)
                putExtra("size", item.size)
                putExtra("price", price * quantity)
            }
            startActivity(intent)
        }
    }
}
