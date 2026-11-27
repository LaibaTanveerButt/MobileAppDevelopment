package com.tradeeasy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.google.android.material.textfield.TextInputEditText
import com.tradeeasy.R
import com.tradeeasy.repository.TradeEasyRepository
import com.tradeeasy.utils.SharedPrefsManager
import kotlinx.coroutines.launch

class EditProfileFragment : Fragment() {

    private lateinit var repo: TradeEasyRepository
    private lateinit var etProfileName: TextInputEditText
    private lateinit var etProfileJob: TextInputEditText
    private lateinit var etProfileDescription: TextInputEditText
    private lateinit var btnSaveProfile: Button
    private lateinit var btnBack: ImageView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_edit_profile, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        repo = TradeEasyRepository(requireContext())

        btnBack = view.findViewById(R.id.btn_back)
        etProfileName = view.findViewById(R.id.et_profile_name)
        etProfileJob = view.findViewById(R.id.et_profile_job)
        etProfileDescription = view.findViewById(R.id.et_profile_description)
        btnSaveProfile = view.findViewById(R.id.btn_save_profile)

        btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        etProfileName.setText(SharedPrefsManager.getUserName(requireContext()))

        btnSaveProfile.setOnClickListener {
            val updatedName = etProfileName.text.toString().trim()

            if (updatedName.isEmpty()) {
                Toast.makeText(requireContext(), "Name field cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Moved to coroutine for thread safety
            lifecycleScope.launch {
                repo.updateUserProfile(updatedName) { success, errorMessage ->
                    if (success) {
                        Toast.makeText(requireContext(), "Profile updated successfully! ✨", Toast.LENGTH_SHORT).show()
                        findNavController().navigateUp()
                    } else {
                        Toast.makeText(requireContext(), "Update Failed: $errorMessage", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
    }
}
