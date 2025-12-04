package com.trios2025dej.androidapp2.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.trios2025dej.androidapp2.R
import com.trios2025dej.androidapp2.model.MenuItem

class MenuAdapter(
    private val items: List<MenuItem>,
    private val onItemClick: (MenuItem) -> Unit
) : RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    inner class MenuViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivItem: ImageView = view.findViewById(R.id.itemImage)
        val tvName: TextView = view.findViewById(R.id.itemName)
        val tvDescription: TextView = view.findViewById(R.id.itemDescription)
        val tvPrice: TextView = view.findViewById(R.id.itemPrice)
        val btnAdd: Button = view.findViewById(R.id.addToCartButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_menu, parent, false)
        return MenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val item = items[position]
        holder.ivItem.setImageResource(item.imageResId)
        holder.tvName.text = item.name
        holder.tvDescription.text = item.description
        holder.tvPrice.text = "$${String.format("%.2f", item.price)}"

        holder.btnAdd.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "${item.name} added to cart",
                Toast.LENGTH_SHORT
            ).show()
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int = items.size
}
