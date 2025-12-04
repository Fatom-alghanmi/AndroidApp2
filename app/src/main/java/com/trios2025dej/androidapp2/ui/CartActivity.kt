package com.trios2025dej.androidapp2.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.trios2025dej.androidapp2.adapter.CartAdapter
import com.trios2025dej.androidapp2.data.CartManager
import com.trios2025dej.androidapp2.databinding.ActivityCartBinding

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // If cart is empty, show a Toast
        if (CartManager.cartItems.isEmpty()) {
            Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
        }

        val adapter = CartAdapter(CartManager.cartItems)
        binding.cartRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.cartRecyclerView.adapter = adapter

        // Show total
        binding.tvTotal.text = "Total: $${String.format("%.2f", CartManager.getTotalAmount())}"

        // Back to menu button
        binding.btnBackToMenu.setOnClickListener {
            finish()
        }
    }
}
