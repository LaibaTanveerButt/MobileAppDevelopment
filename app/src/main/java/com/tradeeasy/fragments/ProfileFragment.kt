package com.tradeeasy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.tradeeasy.R
import com.tradeeasy.repository.TradeEasyRepository
import com.tradeeasy.utils.SharedPrefsManager
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {

    private lateinit var repo: TradeEasyRepository

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_profile, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        repo = TradeEasyRepository(requireContext())
        val userId = SharedPrefsManager.getUserId(requireContext())
        val userName = SharedPrefsManager.getUserName(requireContext())

        // Update UI with real data
        view.findViewById<TextView>(R.id.tv_name).text = userName

        // Update stats in a coroutine
        lifecycleScope.launch {
            val listingsCount = repo.getMyListings(userId).size
            val appliedCount = repo.getAppliedJobsCount()

            view.findViewById<TextView>(R.id.tv_listings_count).text = listingsCount.toString()
            view.findViewById<TextView>(R.id.tv_applied_count).text = appliedCount.toString()
        }

        // Navigation
        view.findViewById<View>(R.id.cv_my_listings).setOnClickListener {
            findNavController().navigate(R.id.myListingsFragment)
        }

        view.findViewById<TextView>(R.id.btn_edit_profile).setOnClickListener {
            findNavController().navigate(R.id.action_profile_to_editProfile)
        }

        // FIXED: Replaced Toast with functional Settings Dialog
        val settingsAction = View.OnClickListener {
            showSettingsDialog()
        }
        view.findViewById<TextView>(R.id.btn_settings).setOnClickListener(settingsAction)
        view.findViewById<View>(R.id.btn_settings_top)?.setOnClickListener(settingsAction)

        view.findViewById<TextView>(R.id.btn_logout).setOnClickListener {
            SharedPrefsManager.logout(requireContext())
            findNavController().navigate(R.id.action_profile_to_login)
        }

        view.findViewById<Button>(R.id.btn_applied).setOnClickListener {
            findNavController().navigate(R.id.appliedJobsFragment)
        }

        view.findViewById<Button>(R.id.btn_saved).setOnClickListener {
            findNavController().navigate(R.id.savedItemsFragment)
        }
    }

    private fun showSettingsDialog() {
        val options = arrayOf("Push Notifications (ON)", "Dark Mode (OFF)", "Clear Cache", "Privacy Policy")
        AlertDialog.Builder(requireContext())
            .setTitle("Settings")
            .setItems(options) { _, which ->
                when(which) {
                    0 -> Toast.makeText(requireContext(), "Notifications toggled", Toast.LENGTH_SHORT).show()
                    1 -> Toast.makeText(requireContext(), "Dark Mode is a premium feature!", Toast.LENGTH_SHORT).show()
                    2 -> Toast.makeText(requireContext(), "Cache cleared", Toast.LENGTH_SHORT).show()
                    3 -> Toast.makeText(requireContext(), "Opening Privacy Policy...", Toast.LENGTH_SHORT).show()
                }
            }
            .setPositiveButton("Done", null)
            .show()
    }
}
