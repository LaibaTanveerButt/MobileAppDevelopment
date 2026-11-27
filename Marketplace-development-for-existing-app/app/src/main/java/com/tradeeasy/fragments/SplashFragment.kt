package com.tradeeasy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.tradeeasy.R
import com.tradeeasy.utils.SharedPrefsManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_splash, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            // Give the emulator a moment to settle and background tasks to finish
            delay(500)

            if (SharedPrefsManager.isLoggedIn(requireContext())) {
                findNavController().navigate(R.id.action_splash_to_home_direct)
            } else {
                view.findViewById<Button>(R.id.btn_get_started).visibility = View.VISIBLE
                view.findViewById<TextView>(R.id.tv_login_link).visibility = View.VISIBLE
            }
        }

        view.findViewById<Button>(R.id.btn_get_started).setOnClickListener {
            findNavController().navigate(R.id.action_splash_to_signup)
        }

        view.findViewById<TextView>(R.id.tv_login_link).setOnClickListener {
            findNavController().navigate(R.id.action_splash_to_login)
        }
    }
}
