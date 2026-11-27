package com.tradeeasy.models

data class MarketplaceItem(
    val id: Int,
    val name: String,
    val category: String,
    val description: String,
    val emoji: String,
    val seller: String,
    val isSaved: Boolean = false,
    val isActive: Boolean = true
)

data class Job(
    val id: Int,
    val title: String,
    val company: String,
    val category: String,
    val salaryRate: String,
    val emoji: String,
    val description: String,
    val isApplied: Boolean = false,
    val isSaved: Boolean = false,
    val status: JobStatus = JobStatus.ACTIVE
)

enum class JobStatus {
    ACTIVE, PENDING, CLOSED
}

data class Message(
    val id: Int,
    val senderName: String,
    val lastMessage: String,
    val timeAgo: String,
    val emoji: String,
    val unreadCount: Int = 0
)

data class UserProfile(
    val name: String = "Alex M.",
    val isVerified: Boolean = true,
    val totalTrades: Int = 12,
    val jobRating: Float = 4.8f
)

// ---- Dummy Data ----
object DummyData {

    val featuredItems = listOf(
        MarketplaceItem(1, "Sneakers", "Fashion", "Brand new Nike shoes size 10", "👟", "Sarah J.", true),
        MarketplaceItem(2, "Guitar", "Music", "Acoustic guitar, great condition", "🎸", "Mike R."),
        MarketplaceItem(3, "Camera", "Electronics", "Canon DSLR camera with lens kit", "📷", "Emma L.", true),
        MarketplaceItem(4, "Gaming PC", "Electronics", "High-end gaming setup", "💻", "Tom K."),
        MarketplaceItem(5, "Drone", "Electronics", "Professional drone with 4K camera", "🚁", "Lisa M.", true),
        MarketplaceItem(6, "Bicycle", "Sports", "Mountain bike, barely used", "🚲", "David P.")
    )

    val recentJobs = listOf(
        Job(1, "Graphic Designer", "@VisionX Agency", "Design", "$800/mo", "🎨", description = "A professional with 10 years experience"),
        Job(2, "Delivery Driver", "@QuickGo Delivery", "Logistics", "$600/mo", "🚗", description = "A professional with 10 years experience"),
        Job(3, "Web Developer", "@TechStart Co.", "IT", "$1200/mo", "💻", description = "A professional with 10 years experience"),
        Job(4, "Content Writer", "@MediaHub", "Writing", "$500/mo", "✍️", description = "A professional with 10 years experience"),
        Job(5, "Logo Designer", "@BrandWorks", "Design", "$300/project", "🖌️", description = "A professional with 10 years experience")
    )

    val appliedJobs = listOf(
        Job(1, "Delivery Driver", "Sarah J.", "Logistics", "$600/mo", "🚗", isApplied = true, status = JobStatus.PENDING, description = "A professional with 10 years experience"),
        Job(2, "Logo Designer", "Sarah J.", "Design", "$300/project", "🖌️", isApplied = true, status = JobStatus.PENDING, description = "A professional with 10 years experience"),
        Job(3, "Handyman Services", "Sarah J.", "Services", "$40/hr", "🔧", isApplied = true, status = JobStatus.PENDING, description = "A professional with 10 years experience")
    )

    val savedItems = listOf(
        MarketplaceItem(1, "Nike Sneakers", "Fashion", "Nike Air Max 2024", "👟", "Sarah J.", true),
        MarketplaceItem(3, "Professional Drone", "Electronics", "DJI Mavic Pro", "🚁", "Emma L.", true),
        MarketplaceItem(4, "Gaming PC", "Electronics", "High-end gaming setup", "💻", "Tom K.", true)
    )

    val messages = listOf(
        Message(1, "Sarah J.", "Is the guitar still available?", "2m ago", "👤", 2),
        Message(2, "Mike R.", "I'll take the sneakers!", "15m ago", "👤"),
        Message(3, "Emma L.", "What's the lowest price?", "1h ago", "👤", 1),
        Message(4, "Tom K.", "Can we meet tomorrow?", "3h ago", "👤"),
        Message(5, "VisionX Agency", "Your portfolio looks great!", "1d ago", "🏢")
    )

    val currentUser = UserProfile()
}