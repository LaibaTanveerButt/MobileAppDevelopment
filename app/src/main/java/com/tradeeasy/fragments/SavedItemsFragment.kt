package com.tradeeasy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tradeeasy.R
import com.tradeeasy.adapters.SavedItemsAdapter
import com.tradeeasy.models.MarketplaceItem
import com.tradeeasy.repository.TradeEasyRepository
import kotlinx.coroutines.launch

class SavedItemsFragment : Fragment() {

    private lateinit var repo: TradeEasyRepository
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvEmpty: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_saved_items, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        repo = TradeEasyRepository(requireContext())
        recyclerView = view.findViewById(R.id.rv_saved_items)
        tvEmpty = view.findViewById(R.id.tv_empty_state)

        view.findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            findNavController().popBackStack()
        }

        setupRecyclerView()
        loadSavedItems()
    }

    private fun setupRecyclerView() {
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun loadSavedItems() {
        lifecycleScope.launch {
            val savedEntities = repo.getSavedItems()
            if (savedEntities.isEmpty()) {
                tvEmpty.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
            } else {
                tvEmpty.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
                
                val items = savedEntities.map {
                    MarketplaceItem(it.id, it.title, it.category, it.description, it.emoji, it.sellerName, it.isSaved)
                }
                
                recyclerView.adapter = SavedItemsAdapter(items) { item ->
                    lifecycleScope.launch {
                        // Toggle save status
                        repo.toggleSaveItem(item.id, item.isSaved)
                        loadSavedItems() // Refresh list
                    }
                }
            }
        }
    }
}
