package com.tradeeasy.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tradeeasy.R
import com.tradeeasy.models.MarketplaceItem

class SavedItemsAdapter(
    private val items: List<MarketplaceItem>,
    private val onItemClick: (MarketplaceItem) -> Unit = {}
) : RecyclerView.Adapter<SavedItemsAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvEmoji: TextView = view.findViewById(R.id.tv_item_emoji)
        val tvName: TextView = view.findViewById(R.id.tv_item_name)
        val tvSeller: TextView = view.findViewById(R.id.tv_seller_name)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_saved, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.tvEmoji.text = item.emoji
        holder.tvName.text = item.name
        holder.tvSeller.text = item.seller
        holder.itemView.setOnClickListener { onItemClick(item) }
    }

    override fun getItemCount() = items.size
}

