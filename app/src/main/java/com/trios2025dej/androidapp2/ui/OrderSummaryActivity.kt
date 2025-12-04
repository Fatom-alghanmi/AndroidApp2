package com.trios2025dej.androidapp2.ui

import android.widget.Toast
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.trios2025dej.androidapp2.databinding.ActivityOrderSummaryBinding

class OrderSummaryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderSummaryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderSummaryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("name")
        val qty = intent.getIntExtra("qty", 1)
        val size = intent.getStringExtra("size")
        val price = intent.getDoubleExtra("price", 0.0)

        binding.summaryName.text = name
        binding.summaryQty.text = "Quantity: $qty"
        binding.summarySize.text = "Size: $size"
        binding.summaryPrice.text = "Total: $${String.format("%.2f", price)}"

        binding.btnBackToMenu.setOnClickListener {
            Toast.makeText(this, "Returning to menu...", Toast.LENGTH_SHORT).show()
            finish() // Go back to MainActivity
        }
    }
}
