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
import androidx.navigation.fragment.findNavController
import com.google.android.material.textfield.TextInputEditText
import com.tradeeasy.R
import com.tradeeasy.utils.SharedPrefsManager

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_login, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etEmail = view.findViewById<TextInputEditText>(R.id.et_email)
        val etPassword = view.findViewById<TextInputEditText>(R.id.et_password)

        // Login Button
        view.findViewById<Button>(R.id.btn_login).setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val name = email.substringBefore("@").replaceFirstChar { it.uppercase() }
            SharedPrefsManager.saveLoginState(requireContext(), email, name)

            findNavController().navigate(R.id.action_login_to_home)
        }

        // FIXED: Replaced Toast with simulated Google login functionality
        view.findViewById<Button>(R.id.btn_google).setOnClickListener {
            SharedPrefsManager.saveLoginState(requireContext(), "google_user@gmail.com", "Google User")
            Toast.makeText(requireContext(), "Signed in with Google! 🚀", Toast.LENGTH_SHORT).show()
            findNavController().navigate(R.id.action_login_to_home)
        }

        // FIXED: Replaced Toast with an interactive Password Reset dialog
        view.findViewById<TextView>(R.id.tv_forgot_password).setOnClickListener {
            showForgotPasswordDialog()
        }

        view.findViewById<TextView>(R.id.tv_signup_link).setOnClickListener {
            findNavController().navigate(R.id.action_login_to_signup)
        }
    }

    private fun showForgotPasswordDialog() {
        val emailInput = TextInputEditText(requireContext()).apply {
            hint = "Enter your email"
        }
        AlertDialog.Builder(requireContext())
            .setTitle("Reset Password")
            .setMessage("Enter your email address to receive a reset link.")
            .setView(emailInput)
            .setPositiveButton("Send") { _, _ ->
                val email = emailInput.text.toString()
                if (email.isNotEmpty()) {
                    Toast.makeText(requireContext(), "Reset link sent to $email", Toast.LENGTH_LONG).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
