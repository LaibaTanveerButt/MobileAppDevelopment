package com.tradeeasy.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tradeeasy.R
import com.tradeeasy.models.MarketplaceItem

class FeaturedItemsAdapter(
    private val items: List<MarketplaceItem>,
    private val onItemClick: (MarketplaceItem) -> Unit
) : RecyclerView.Adapter<FeaturedItemsAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvEmoji: TextView = view.findViewById(R.id.tv_item_emoji)
        // FIXED: Changed from tv_detail_title to tv_item_name to match your item layout
        val tvTitle: TextView = view.findViewById(R.id.tv_item_name)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // FIXED: Changed layout from fragment_item_detail to item_featured
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_featured_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.tvTitle.text = item.name
        holder.tvEmoji.text = item.emoji

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int = items.size
}