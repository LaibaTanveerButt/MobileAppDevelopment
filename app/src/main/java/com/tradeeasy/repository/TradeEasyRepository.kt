package com.tradeeasy.repository

import android.content.Context
import androidx.room.withTransaction
import com.tradeeasy.data.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TradeEasyRepository(private val context: Context) {

    private val db by lazy { AppDatabase.getDatabase(context) }
    private val itemDao by lazy { db.itemDao() }
    private val jobDao by lazy { db.jobDao() }
    private val messageDao by lazy { db.messageDao() }

    // --- Items ---
    suspend fun getAllItems(): List<ItemEntity> = withContext(Dispatchers.IO) {
        itemDao.getAllItems()
    }
    
    suspend fun getSavedItems(): List<ItemEntity> = withContext(Dispatchers.IO) {
        itemDao.getSavedItems()
    }
    
    suspend fun getMyListings(userId: String): List<ItemEntity> = withContext(Dispatchers.IO) {
        itemDao.getMyListings(userId)
    }
    
    suspend fun searchItems(query: String): List<ItemEntity> = withContext(Dispatchers.IO) {
        itemDao.searchItems(query)
    }
    
    suspend fun addItem(item: ItemEntity): Long = withContext(Dispatchers.IO) {
        itemDao.insertItem(item)
    }

    suspend fun toggleSaveItem(itemId: Int, currentlySaved: Boolean) = withContext(Dispatchers.IO) {
        itemDao.updateSavedStatus(itemId, !currentlySaved)
    }

    // --- Authentication ---
    fun signUpUser(email: String, name: String, callback: (Boolean, String?) -> Unit) {
        try {
            com.tradeeasy.utils.SharedPrefsManager.saveLoginState(context, email, name)
            callback(true, null)
        } catch (e: Exception) {
            callback(false, e.localizedMessage)
        }
    }

    // --- Profile Management ---
    fun updateUserProfile(newName: String, callback: (Boolean, String?) -> Unit) {
        try {
            if (newName.isBlank()) {
                callback(false, "Name cannot be empty")
                return
            }
            val currentEmail = com.tradeeasy.utils.SharedPrefsManager.getUserEmail(context)
            com.tradeeasy.utils.SharedPrefsManager.saveLoginState(context, currentEmail, newName)
            callback(true, null)
        } catch (e: Exception) {
            callback(false, e.localizedMessage)
        }
    }

    // --- Jobs ---
    suspend fun getAllJobs(): List<JobEntity> = withContext(Dispatchers.IO) {
        jobDao.getAllJobs()
    }
    
    suspend fun getAppliedJobs(): List<JobEntity> = withContext(Dispatchers.IO) {
        jobDao.getAppliedJobs()
    }
    
    suspend fun searchJobs(query: String): List<JobEntity> = withContext(Dispatchers.IO) {
        jobDao.searchJobs(query)
    }
    
    suspend fun addJob(job: JobEntity): Long = withContext(Dispatchers.IO) {
        jobDao.insertJob(job)
    }

    suspend fun applyForJob(jobId: Int) = withContext(Dispatchers.IO) {
        jobDao.updateAppliedStatus(jobId, true)
    }

    suspend fun toggleSaveJob(jobId: Int, currentlySaved: Boolean) = withContext(Dispatchers.IO) {
        jobDao.updateSavedStatus(jobId, !currentlySaved)
    }

    // --- Messages ---
    suspend fun getAllMessages(): List<MessageEntity> = withContext(Dispatchers.IO) {
        messageDao.getAllMessages()
    }
    
    suspend fun sendMessage(message: MessageEntity) = withContext(Dispatchers.IO) {
        messageDao.insertMessage(message)
    }

    // --- Stats Helpers ---
    suspend fun getSavedItemsCount(): Int = withContext(Dispatchers.IO) { 
        itemDao.getSavedItems().size 
    }
    
    suspend fun getAppliedJobsCount(): Int = withContext(Dispatchers.IO) { 
        jobDao.getAppliedJobs().size 
    }

    suspend fun seedDemoDataIfEmpty() = withContext(Dispatchers.IO) {
        if (itemDao.countItems() > 0) return@withContext

        db.withTransaction {
            val demoItems = listOf(
                ItemEntity(title = "Nike Air Max 2024", category = "Fashion", description = "Brand new sneakers, size 10. Never worn.", price = "$120", emoji = "👟", sellerName = "Sarah J.", sellerId = "seed_1"),
                ItemEntity(title = "Acoustic Guitar", category = "Music", description = "Yamaha acoustic guitar with case. Great condition.", price = "$200", emoji = "🎸", sellerName = "Mike R.", sellerId = "seed_2"),
                ItemEntity(title = "Canon DSLR Camera", category = "Electronics", description = "Canon EOS 200D with 18-55mm kit lens.", price = "$450", emoji = "📷", sellerName = "Emma L.", sellerId = "seed_3"),
                ItemEntity(title = "Gaming PC Setup", category = "Electronics", description = "RTX 3080, i9, 32GB RAM. Full setup.", price = "$1800", emoji = "💻", sellerName = "Tom K.", sellerId = "seed_4"),
                ItemEntity(title = "Mountain Bicycle", category = "Sports", description = "Trek mountain bike, barely used.", price = "$350", emoji = "🚲", sellerName = "David P.", sellerId = "seed_5")
            )
            itemDao.insertItems(demoItems)

            val demoJobs = listOf(
                JobEntity(title = "Graphic Designer", company = "@VisionX Agency", category = "Design", salaryRate = "$800/mo", description = "Creative designer needed.", emoji = "🎨", posterId = "seed_1"),
                JobEntity(title = "Delivery Driver", company = "@QuickGo", category = "Logistics", salaryRate = "$600/mo", description = "Reliable driver needed.", emoji = "🚗", posterId = "seed_2"),
                JobEntity(title = "Web Developer", company = "@TechStart", category = "IT", salaryRate = "$1200/mo", description = "Full-stack experience required.", emoji = "💻", posterId = "seed_3")
            )
            jobDao.insertJobs(demoJobs)

            messageDao.insertMessage(MessageEntity(senderName = "Sarah J.", senderId = "seed_1", lastMessage = "Is it still available?", timeAgo = "2m ago", emoji = "👤", unreadCount = 1))
        }
    }
}
