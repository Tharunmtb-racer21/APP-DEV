package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey val email: String,
    val name: String,
    val role: String, // "ADMIN" or "CUSTOMER"
    val phoneNumber: String = ""
)

@Entity(tableName = "menu_items")
data class MenuItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: String, // "Starters", "Main Course", "Desserts", "Beverages"
    val description: String,
    val price: Double,
    val isAvailable: Boolean = true,
    val imageUrl: String = "",
    val preparationTime: String = "10 mins"
)

@Entity(tableName = "reservations")
data class Reservation(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val customerEmail: String,
    val customerName: String,
    val customerPhone: String,
    val date: String,
    val time: String,
    val guestCount: Int,
    val status: String = "PENDING", // "PENDING", "CONFIRMED", "CANCELLED"
    val specialNotes: String = ""
)

@Entity(tableName = "reviews")
data class Review(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val customerName: String,
    val feedback: String,
    val rating: Int, // 1 to 5
    val date: Long = System.currentTimeMillis(),
    val isApproved: Boolean = false
)

@Entity(tableName = "articles")
data class Article(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val category: String, // "Philosophy", "Ingredients", "Healthy Tips"
    val content: String,
    val author: String = "Padayal Founder",
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "contacts")
data class Contact(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val email: String,
    val message: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "gallery")
data class GalleryItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val category: String, // "Dishes", "Interior", "Events"
    val imageUrl: String = "",
    val description: String = ""
)

@Entity(tableName = "orders")
data class Order(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val customerEmail: String,
    val customerName: String,
    val itemsSummary: String, // e.g. "Banana Stem Pepper Salad x 2, Natural Beetroot Halwa x 1"
    val totalAmount: Double,
    val status: String = "CONFIRMED", // "CONFIRMED", "PREPARING", "PACKED", "OUT_FOR_DELIVERY", "DELIVERED"
    val timestamp: Long = System.currentTimeMillis(),
    val address: String,
    val paymentMethod: String = "UPI / Net Banking",
    val couponApplied: String = "",
    val discountDescription: String = "",
    val riderName: String = "Karthik Raja (Partner)",
    val riderPhone: String = "+91 9443210987",
    val distanceKm: Double = 3.8,
    val riderLatOffset: Float = 0f, // used for real-time live map rendering
    val riderLngOffset: Float = 0f
)

@Entity(tableName = "coupons")
data class Coupon(
    @PrimaryKey val code: String,
    val discountPercent: Double,
    val minSpend: Double,
    val description: String
)

