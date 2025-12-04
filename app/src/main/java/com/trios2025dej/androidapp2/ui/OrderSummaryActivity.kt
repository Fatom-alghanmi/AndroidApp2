package com.trios2025dej.androidapp2.ui

import android.os.Bundle
import android.widget.Toast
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

        if (size != null) {
            binding.summarySize.text = "Size: $size"
            binding.summarySize.visibility = android.view.View.VISIBLE
        } else {
            binding.summarySize.visibility = android.view.View.GONE
        }

        binding.summaryPrice.text = "Total: $${String.format("%.2f", price)}"

        binding.btnBackToMenu.setOnClickListener {
            Toast.makeText(this, "Returning to menu...", Toast.LENGTH_SHORT).show()
            finish() // Go back to MainActivity
        }
    }
}
