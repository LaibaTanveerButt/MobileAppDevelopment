package com.tradeeasy.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tradeeasy.R
import com.tradeeasy.models.Message

class MessagesAdapter(
    private val messages: List<Message>,
    private val onClick: (Message) -> Unit = {}
) : RecyclerView.Adapter<MessagesAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvAvatar: TextView = view.findViewById(R.id.tv_avatar)
        val tvSenderName: TextView = view.findViewById(R.id.tv_sender_name)
        val tvLastMessage: TextView = view.findViewById(R.id.tv_last_message)
        val tvTime: TextView = view.findViewById(R.id.tv_time)
        val tvUnread: TextView = view.findViewById(R.id.tv_unread)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_message, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val msg = messages[position]
        holder.tvAvatar.text = msg.emoji
        holder.tvSenderName.text = msg.senderName
        holder.tvLastMessage.text = msg.lastMessage
        holder.tvTime.text = msg.timeAgo

        if (msg.unreadCount > 0) {
            holder.tvUnread.visibility = View.VISIBLE
            holder.tvUnread.text = msg.unreadCount.toString()
        } else {
            holder.tvUnread.visibility = View.GONE
        }

        holder.itemView.setOnClickListener { onClick(msg) }
    }

    override fun getItemCount() = messages.size
}