package com.trios2025dej.androidapp2.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.trios2025dej.androidapp2.R
import com.trios2025dej.androidapp2.model.OrderItem

class CartAdapter(
    private val items: List<OrderItem>
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvQty: TextView = view.findViewById(R.id.tvQty)
        val tvSize: TextView = view.findViewById(R.id.tvSize)
        val tvPrice: TextView = view.findViewById(R.id.tvPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items[position]
        holder.tvName.text = item.item.name
        holder.tvQty.text = "Qty: ${item.quantity}"
        holder.tvSize.text = if (item.item.isDrink) "Size: ${item.size}" else ""
        holder.tvPrice.text = "$${String.format("%.2f", item.getTotalPrice())}"
    }

    override fun getItemCount(): Int = items.size
}
