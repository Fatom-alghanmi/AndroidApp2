package com.trios2025dej.androidapp2

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.trios2025dej.androidapp2.adapter.MenuAdapter
import com.trios2025dej.androidapp2.data.MenuDataSource
import com.trios2025dej.androidapp2.databinding.ActivityMainBinding
import com.trios2025dej.androidapp2.ui.CartActivity
import com.trios2025dej.androidapp2.ui.DrinkDetailActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = MenuAdapter(MenuDataSource.menuItems) { item ->
            val intent = Intent(this, DrinkDetailActivity::class.java)
            intent.putExtra("itemId", item.id)
            startActivity(intent)
        }

        binding.drinkRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.drinkRecyclerView.adapter = adapter

    }
}
