package com.tradeeasy

import android.app.Application
import android.content.Context
import com.tradeeasy.repository.TradeEasyRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class TradeEasyApp : Application() {

    lateinit var repository: TradeEasyRepository
    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    override fun onCreate() {
        super.onCreate()
        
        repository = TradeEasyRepository(this)
        
        // Use Default dispatcher to avoid blocking during startup
        applicationScope.launch {
            // Pre-load prefs
            getSharedPreferences("tradeeasy_prefs", Context.MODE_PRIVATE)
            
            // Seed DB on IO thread
            launch(Dispatchers.IO) {
                try {
                    repository.seedDemoDataIfEmpty()
                } catch (e: Exception) { }
            }
        }
    }
}
