package com.tradeeasy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.tradeeasy.R
import com.tradeeasy.data.MessageEntity
import com.tradeeasy.repository.TradeEasyRepository
import kotlinx.coroutines.launch

class ItemDetailFragment : Fragment() {

    private lateinit var repo: TradeEasyRepository

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_item_detail, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        repo = TradeEasyRepository(requireContext())

        val tvEmoji = view.findViewById<TextView>(R.id.tv_detail_emoji)
        val tvTitle = view.findViewById<TextView>(R.id.tv_detail_title)
        val tvCategory = view.findViewById<TextView>(R.id.tv_detail_category)
        val tvDescription = view.findViewById<TextView>(R.id.tv_detail_description)
        val tvSeller = view.findViewById<TextView>(R.id.tv_detail_seller)
        val btnMessageSeller = view.findViewById<Button>(R.id.btn_message_seller)
        
        view.findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            findNavController().popBackStack()
        }

        arguments?.let { bundle ->
            val itemTitle = bundle.getString("itemTitle", "Item Listing")
            val sellerName = bundle.getString("itemSeller", "Community Member")
            val emoji = bundle.getString("itemEmoji", "📦")

            tvEmoji.text = emoji
            tvTitle.text = itemTitle
            tvCategory.text = bundle.getString("itemCategory", "General")
            tvDescription.text = bundle.getString("itemDescription", "No structural description provided.")
            tvSeller.text = "Posted by: $sellerName"

            btnMessageSeller.setOnClickListener {
                lifecycleScope.launch {
                    // Real Functionality: Create a new message in the database
                    repo.sendMessage(MessageEntity(
                        senderName = sellerName,
                        senderId = "user_${System.currentTimeMillis()}", // Mock ID
                        lastMessage = "Hi, I'm interested in your $itemTitle!",
                        timeAgo = "Just now",
                        emoji = emoji
                    ))
                    
                    Toast.makeText(requireContext(), "Message sent to $sellerName!", Toast.LENGTH_SHORT).show()
                    
                    // Navigate to Messages screen to see the conversation
                    findNavController().navigate(R.id.messagesFragment)
                }
            }
        }
    }
}
