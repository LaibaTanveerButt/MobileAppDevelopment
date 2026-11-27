package com.tradeeasy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.textfield.TextInputEditText
import com.tradeeasy.R
import com.tradeeasy.repository.TradeEasyRepository
import com.tradeeasy.utils.SharedPrefsManager

class SignupFragment : Fragment() {

    private lateinit var repo: TradeEasyRepository
    private var selectedAccountType = "Buyer/Trader" // Default assignment tracking

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_signup, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        repo = TradeEasyRepository(requireContext())

        val etName = view.findViewById<TextInputEditText>(R.id.et_name)
        val etEmail = view.findViewById<TextInputEditText>(R.id.et_email)
        val etPassword = view.findViewById<TextInputEditText>(R.id.et_password)

        val btnTypeBuyer = view.findViewById<Button>(R.id.btn_type_buyer)
        val btnTypeSeller = view.findViewById<Button>(R.id.btn_type_seller)

        // Visual Toggle Handling logic for Intent Type
        btnTypeBuyer.setOnClickListener {
            selectedAccountType = "Buyer/Trader"
            btnTypeBuyer.setBackgroundResource(R.drawable.bg_button_orange)
            btnTypeBuyer.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))

            btnTypeSeller.setBackgroundResource(android.R.color.transparent)
            btnTypeSeller.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_secondary))
        }

        btnTypeSeller.setOnClickListener {
            selectedAccountType = "Seller/Poster"
            btnTypeSeller.setBackgroundResource(R.drawable.bg_button_orange)
            btnTypeSeller.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))

            btnTypeBuyer.setBackgroundResource(android.R.color.transparent)
            btnTypeBuyer.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_secondary))
        }

        view.findViewById<Button>(R.id.btn_create_account).setOnClickListener {
            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // Input Validation checks including the explicit Name field input
            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (password.length < 6) {
                Toast.makeText(requireContext(), "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save state & execute registration sequence safely via wrapper
            repo.signUpUser(email, name) { success, errorMessage ->
                if (success) {
                    // Optional: Save preferred account type tracking locally if needed
                    // SharedPrefsManager.saveAccountType(requireContext(), selectedAccountType)

                    Toast.makeText(requireContext(), "Account created! Welcome, $name 🎉", Toast.LENGTH_SHORT).show()
                    findNavController().navigate(R.id.action_signup_to_home)
                } else {
                    Toast.makeText(requireContext(), "Registration Error: $errorMessage", Toast.LENGTH_LONG).show()
                }
            }
        }

        view.findViewById<TextView>(R.id.tv_login_link).setOnClickListener {
            findNavController().navigate(R.id.action_signup_to_login)
        }
    }
}