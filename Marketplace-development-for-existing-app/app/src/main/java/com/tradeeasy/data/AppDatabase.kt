package com.tradeeasy.data

import android.content.Context
import androidx.room.*

@Entity(tableName = "items")
data class ItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val category: String,
    val description: String,
    val price: String = "",
    val emoji: String = "📦",
    val sellerName: String,
    val sellerId: String,
    val isSaved: Boolean = false,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "jobs")
data class JobEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val company: String,
    val category: String,
    val salaryRate: String,
    val description: String = "",
    val emoji: String = "💼",
    val posterId: String,
    val isApplied: Boolean = false,
    val isSaved: Boolean = false,
    val status: String = "ACTIVE",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val senderName: String,
    val senderId: String,
    val lastMessage: String,
    val timeAgo: String,
    val emoji: String = "👤",
    val unreadCount: Int = 0,
    val conversationId: String = ""
)

@Dao
@JvmSuppressWildcards
interface ItemDao {
    @Query("SELECT COUNT(*) FROM items")
    suspend fun countItems(): Int

    @Query("SELECT * FROM items ORDER BY createdAt DESC LIMIT 50")
    suspend fun getAllItems(): List<ItemEntity>

    @Query("SELECT * FROM items WHERE isSaved = 1 LIMIT 50")
    suspend fun getSavedItems(): List<ItemEntity>

    @Query("SELECT * FROM items WHERE sellerId = :userId LIMIT 50")
    suspend fun getMyListings(userId: String): List<ItemEntity>

    @Query("SELECT * FROM items WHERE title LIKE '%' || :query || '%' LIMIT 50")
    suspend fun searchItems(query: String): List<ItemEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: ItemEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<ItemEntity>)

    @Query("UPDATE items SET isSaved = :saved WHERE id = :itemId")
    suspend fun updateSavedStatus(itemId: Int, saved: Boolean)
}

@Dao
@JvmSuppressWildcards
interface JobDao {
    @Query("SELECT * FROM jobs ORDER BY createdAt DESC LIMIT 50")
    suspend fun getAllJobs(): List<JobEntity>

    @Query("SELECT * FROM jobs WHERE isApplied = 1 LIMIT 50")
    suspend fun getAppliedJobs(): List<JobEntity>

    @Query("SELECT * FROM jobs WHERE title LIKE '%' || :query || '%' LIMIT 50")
    suspend fun searchJobs(query: String): List<JobEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJob(job: JobEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJobs(jobs: List<JobEntity>)

    @Query("UPDATE jobs SET isApplied = :applied WHERE id = :jobId")
    suspend fun updateAppliedStatus(jobId: Int, applied: Boolean)

    @Query("UPDATE jobs SET isSaved = :saved WHERE id = :jobId")
    suspend fun updateSavedStatus(jobId: Int, saved: Boolean)
}

@Dao
@JvmSuppressWildcards
interface MessageDao {
    @Query("SELECT * FROM messages ORDER BY id DESC LIMIT 50")
    suspend fun getAllMessages(): List<MessageEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: MessageEntity)
}

@Database(
    entities = [ItemEntity::class, JobEntity::class, MessageEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun itemDao(): ItemDao
    abstract fun jobDao(): JobDao
    abstract fun messageDao(): MessageDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tradeeasy_database"
                )
                    .setJournalMode(JournalMode.WRITE_AHEAD_LOGGING)
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
