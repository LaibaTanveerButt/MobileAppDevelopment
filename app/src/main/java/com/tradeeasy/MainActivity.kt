package com.tradeeasy

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.NavOptions
import androidx.navigation.fragment.NavHostFragment

class MainActivity : AppCompatActivity() {

    private lateinit var navController: NavController
    private lateinit var bottomNav: View
    private lateinit var tvHome: TextView
    private lateinit var tvMessages: TextView
    private lateinit var tvListings: TextView
    private lateinit var tvProfile: TextView

    private var colorAccent: Int = 0
    private var colorSecondary: Int = 0

    private val bottomNavDestinations = setOf(
        R.id.homeFragment,
        R.id.profileFragment,
        R.id.messagesFragment,
        R.id.myListingsFragment
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Cache colors
        colorAccent = ContextCompat.getColor(this, R.color.accent)
        colorSecondary = ContextCompat.getColor(this, R.color.text_secondary)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        bottomNav   = findViewById(R.id.bottom_nav)
        tvHome      = findViewById(R.id.nav_home_text)
        tvMessages  = findViewById(R.id.nav_messages_text)
        tvListings  = findViewById(R.id.nav_listings_text)
        tvProfile   = findViewById(R.id.nav_profile_text)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            val isBottomNavVisible = destination.id in bottomNavDestinations
            bottomNav.visibility = if (isBottomNavVisible) View.VISIBLE else View.GONE
            if (isBottomNavVisible) {
                updateNavSelection(destination.id)
            }
        }

        findViewById<View>(R.id.nav_home).setOnClickListener     { navigateTo(R.id.homeFragment) }
        findViewById<View>(R.id.nav_messages).setOnClickListener { navigateTo(R.id.messagesFragment) }
        findViewById<View>(R.id.nav_add).setOnClickListener      { navigateTo(R.id.addItemFragment) }
        findViewById<View>(R.id.nav_listings).setOnClickListener { navigateTo(R.id.myListingsFragment) }
        findViewById<View>(R.id.nav_profile).setOnClickListener  { navigateTo(R.id.profileFragment) }
    }

    private fun navigateTo(destinationId: Int) {
        if (navController.currentDestination?.id == destinationId) return
        val options = NavOptions.Builder()
            .setLaunchSingleTop(true)
            .setPopUpTo(R.id.homeFragment, false)
            .build()
        try {
            navController.navigate(destinationId, null, options)
        } catch (e: Exception) {
            navController.navigate(destinationId)
        }
    }

    private fun updateNavSelection(destinationId: Int) {
        tvHome.setTextColor(colorSecondary)
        tvMessages.setTextColor(colorSecondary)
        tvListings.setTextColor(colorSecondary)
        tvProfile.setTextColor(colorSecondary)

        when (destinationId) {
            R.id.homeFragment       -> tvHome.setTextColor(colorAccent)
            R.id.messagesFragment   -> tvMessages.setTextColor(colorAccent)
            R.id.myListingsFragment -> tvListings.setTextColor(colorAccent)
            R.id.profileFragment    -> tvProfile.setTextColor(colorAccent)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
