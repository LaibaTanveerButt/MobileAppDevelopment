package com.tradeeasy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tradeeasy.R
import com.tradeeasy.adapters.MessagesAdapter
import com.tradeeasy.models.Message
import com.tradeeasy.repository.TradeEasyRepository
import kotlinx.coroutines.launch

class MessagesFragment : Fragment() {

    private lateinit var repo: TradeEasyRepository
    private lateinit var rvMessages: RecyclerView
    private lateinit var tvEmpty: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_messages, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        repo = TradeEasyRepository(requireContext())
        rvMessages = view.findViewById(R.id.rv_messages)
        tvEmpty = view.findViewById(R.id.tv_empty_state)

        rvMessages.layoutManager = LinearLayoutManager(requireContext())

        loadMessages()
    }

    private fun loadMessages() {
        // Using lifecycleScope.launch handles the background work and
        // automatically returns to the main thread for UI updates.
        viewLifecycleOwner.lifecycleScope.launch {
            val messages = repo.getAllMessages().map {
                Message(
                    id = it.id,
                    senderName = it.senderName,
                    lastMessage = it.lastMessage,
                    timeAgo = it.timeAgo,
                    emoji = it.emoji,
                    unreadCount = it.unreadCount
                )
            }

            if (messages.isEmpty()) {
                tvEmpty.visibility = View.VISIBLE
                rvMessages.visibility = View.GONE
            } else {
                tvEmpty.visibility = View.GONE
                rvMessages.visibility = View.VISIBLE
                rvMessages.adapter = MessagesAdapter(messages) {
                    // Handle click if needed
                }
            }
        }
    }
}
