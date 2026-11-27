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
import com.tradeeasy.repository.TradeEasyRepository
import com.tradeeasy.utils.SharedPrefsManager
import kotlinx.coroutines.launch

class MyListingsFragment : Fragment() {

    private lateinit var repo: TradeEasyRepository
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvEmpty: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_my_listings, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        repo = TradeEasyRepository(requireContext())
        recyclerView = view.findViewById(R.id.rv_my_listings)
        tvEmpty = view.findViewById(R.id.tv_empty_state)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        loadListings()
    }

    private fun loadListings() {
        val userId = SharedPrefsManager.getUserId(requireContext())
        viewLifecycleOwner.lifecycleScope.launch {
            val myListings = repo.getMyListings(userId)

            if (myListings.isEmpty()) {
                tvEmpty.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
            } else {
                tvEmpty.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE
                // Set your adapter here if you have a MyListingsAdapter
            }
        }
    }
}
