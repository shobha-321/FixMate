package com.qless.fixmate_homerepairandmaintainancemanagemenet.ui.theme.models

import androidx.compose.ui.graphics.Color

data class ServiceCategory(
    val id: String,
    val title: String,
    val emoji: String,
    val color: Color,
    val estimatedPrice: Double,
    val description: String,
    val maintenanceInterval: String = "6 Months"
)

data class FeaturedTechnician(
    val id: String = "TECH-${(1000..9999).random()}",
    val name: String,
    val service: String,
    val rating: String = "5.0 ★",
    val price: String = "$45/hr",
    val phone: String = "+1 (555) 000-0000",
    val email: String = "",
    val experienceYears: Int = 3,
    val totalJobs: Int = 12,
    val emoji: String = "👨‍🔧",
    val bio: String = "Verified expert providing top-quality repair and maintenance services.",
    val location: String = "Metro Area",
    val isVerified: Boolean = true,
    val isAvailable: Boolean = true
)

data class RepairRequest(
    val id: String,
    val serviceName: String,
    val category: String,
    val technicianName: String,
    val technicianPhone: String,
    val technicianExperience: Int,
    val technicianRating: Double,
    val date: String,
    val timeSlot: String,
    val status: String, // "Pending", "Accepted", "Technician Assigned", "In Progress", "Completed", "Cancelled"
    val statusBgColor: Color,
    val statusTextColor: Color,
    val estimatedCost: Double,
    val photoUrls: List<String> = emptyList(),
    val address: String = "123 Main Street, Suite 4B",
    val isEmergency: Boolean = false,
    var userRating: Int? = null,
    var userReview: String? = null,
    var isPaid: Boolean = false,
    var paymentMethod: String = "Google Pay",
    val invoiceId: String = "INV-${(10000..99999).random()}"
)

data class AppNotification(
    val id: String,
    val title: String,
    val message: String,
    val timestamp: String,
    val isRead: Boolean = false,
    val type: String // "status_update", "reminder", "emergency", "payment"
)

data class ChatMessage(
    val id: String,
    val text: String,
    val isUser: Boolean,
    val timestamp: String,
    val suggestedService: String? = null
)

data class MaintenanceReminder(
    val id: String,
    val title: String,
    val category: String,
    val dueDate: String,
    val isDueNow: Boolean,
    val description: String,
    val estimatedCost: Double
)
