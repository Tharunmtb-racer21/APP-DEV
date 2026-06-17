package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class PadayalViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PadayalRepository

    // Session State
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser.asStateFlow()

    // Menu Filtering/Sorting States
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _selectedPriceSort = MutableStateFlow("NONE") // "Ascending", "Descending", "NONE"
    val selectedPriceSort: StateFlow<String> = _selectedPriceSort.asStateFlow()

    private val _selectedRatingFilter = MutableStateFlow(0) // 0 to 5-stars
    val selectedRatingFilter: StateFlow<Int> = _selectedRatingFilter.asStateFlow()

    // Active Cart & Wishlist State
    private val _cartItems = MutableStateFlow<Map<MenuItem, Int>>(emptyMap())
    val cartItems: StateFlow<Map<MenuItem, Int>> = _cartItems.asStateFlow()

    private val _wishlistIds = MutableStateFlow<Set<Int>>(emptySet())
    val wishlistIds: StateFlow<Set<Int>> = _wishlistIds.asStateFlow()

    // Coupon applied state
    private val _appliedCoupon = MutableStateFlow<Coupon?>(null)
    val appliedCoupon: StateFlow<Coupon?> = _appliedCoupon.asStateFlow()

    // Active tracking order for Zomato-style Map rendering
    private val _activeTrackingOrder = MutableStateFlow<Order?>(null)
    val activeTrackingOrder: StateFlow<Order?> = _activeTrackingOrder.asStateFlow()

    // UI Status Dialog State
    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    init {
        val database = AppDatabase.getDatabase(application)
        repository = PadayalRepository(database)

        // Seed default parameters offline
        viewModelScope.launch {
            repository.seedDatabaseIfEmpty()
            // Auto login guest user for instant premium experience
            val defaultGuest = repository.getUserByEmail("guest@padayal.com")
            _currentUser.value = defaultGuest
        }
    }

    // Clear Toast message after viewing
    fun clearToast() {
        _toastMessage.value = null
    }

    fun showToast(msg: String) {
        _toastMessage.value = msg
    }

    // Authentication Logic
    fun login(email: String, name: String = "", onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val normalizedEmail = email.trim().lowercase()
            if (normalizedEmail.isEmpty()) {
                _toastMessage.value = "Email address cannot be empty"
                onResult(false)
                return@launch
            }

            var user = repository.getUserByEmail(normalizedEmail)
            if (user == null) {
                // If the email is the admin seed
                val role = if (normalizedEmail == "admin@padayal.com") "ADMIN" else "CUSTOMER"
                val finalName = if (name.isNotEmpty()) name else if (role == "ADMIN") "Padayal Director" else "Valued Guest"
                user = User(normalizedEmail, finalName, role, "")
                repository.insertUser(user)
            }
            _currentUser.value = user
            _toastMessage.value = "Welcome back, ${user.name}!"
            onResult(true)
        }
    }

    fun signUp(email: String, name: String, phone: String, role: String = "CUSTOMER") {
        viewModelScope.launch {
            val normalizedEmail = email.trim().lowercase()
            if (normalizedEmail.isEmpty() || name.trim().isEmpty()) {
                _toastMessage.value = "Please fill in Email and Name"
                return@launch
            }
            val user = User(normalizedEmail, name.trim(), role, phone.trim())
            repository.insertUser(user)
            _currentUser.value = user
            _toastMessage.value = "Account created. Welcome, ${user.name}!"
        }
    }

    fun logout() {
        _currentUser.value = null
        _toastMessage.value = "Logged out successfully"
    }

    // Expose flows from Repository
    val menuItems: StateFlow<List<MenuItem>> = repository.allMenuItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Filtered and Sorted Menu Flow
    val filteredMenuItems: StateFlow<List<MenuItem>> = combine(
        menuItems,
        _searchQuery,
        _selectedCategory,
        _selectedPriceSort,
        _selectedRatingFilter
    ) { items, query, category, priceSort, ratingFilter ->
        val filtered = items.filter { item ->
            val matchesSearch = item.name.contains(query, ignoreCase = true) || 
                                item.description.contains(query, ignoreCase = true)
            val matchesCategory = category == "All" || item.category.equals(category, ignoreCase = true)
            
            val mockRating = 4.0 + (item.id % 11) * 0.1
            val matchesRating = mockRating >= ratingFilter.toDouble()

            matchesSearch && matchesCategory && matchesRating
        }
        
        when (priceSort) {
            "Ascending", "LOW_TO_HIGH" -> filtered.sortedBy { item -> item.price }
            "Descending", "HIGH_TO_LOW" -> filtered.sortedByDescending { item -> item.price }
            else -> filtered
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val reservations: StateFlow<List<Reservation>> = repository.allReservations
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val userReservations: StateFlow<List<Reservation>> = _currentUser.flatMapLatest { user ->
        if (user == null) flowOf(emptyList())
        else if (user.role == "ADMIN") repository.allReservations
        else repository.getReservationsForEmail(user.email)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allReviews: StateFlow<List<Review>> = repository.allReviews
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val approvedReviews: StateFlow<List<Review>> = repository.approvedReviews
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val articles: StateFlow<List<Article>> = repository.allArticles
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val contacts: StateFlow<List<Contact>> = repository.allContacts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val galleryItems: StateFlow<List<GalleryItem>> = repository.allGalleryItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Menu Actions
    fun updateQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateCategory(category: String) {
        _selectedCategory.value = category
    }

    fun addMenuItem(name: String, category: String, description: String, price: Double, prepTime: String, available: Boolean) {
        viewModelScope.launch {
            if (name.isEmpty() || description.isEmpty() || price <= 0.0) {
                _toastMessage.value = "Please complete all menu item details"
                return@launch
            }
            val item = MenuItem(
                name = name,
                category = category,
                description = description,
                price = price,
                isAvailable = available,
                preparationTime = prepTime
            )
            repository.insertMenuItem(item)
            _toastMessage.value = "$name added to menu!"
        }
    }

    fun updateMenuItem(item: MenuItem) {
        viewModelScope.launch {
            repository.updateMenuItem(item)
            _toastMessage.value = "Menu item updated"
        }
    }

    fun deleteMenuItem(id: Int) {
        viewModelScope.launch {
            repository.deleteMenuItem(id)
            _toastMessage.value = "Dishes updated successfully"
        }
    }

    // Reservation actions
    fun bookTable(date: String, time: String, guestCount: Int, specialNotes: String) {
        val user = _currentUser.value
        if (user == null) {
            _toastMessage.value = "Please log in to register a booking"
            return
        }
        viewModelScope.launch {
            if (date.isEmpty() || time.isEmpty() || guestCount <= 0) {
                _toastMessage.value = "Select valid details to book your table"
                return@launch
            }
            val booking = Reservation(
                customerEmail = user.email,
                customerName = user.name,
                customerPhone = user.phoneNumber.ifEmpty { "+123-456-789" },
                date = date,
                time = time,
                guestCount = guestCount,
                specialNotes = specialNotes,
                status = "PENDING"
            )
            repository.insertReservation(booking)
            _toastMessage.value = "Reservation requested for $date at $time. Waiting for Admin approval!"
        }
    }

    fun updateReservationStatus(id: Int, reservation: Reservation, status: String) {
        viewModelScope.launch {
            val updated = reservation.copy(status = status)
            repository.updateReservation(updated)
            _toastMessage.value = "Reservation updated package to $status"
        }
    }

    fun deleteReservation(id: Int) {
        viewModelScope.launch {
            repository.deleteReservation(id)
            _toastMessage.value = "Reservation removed"
        }
    }

    // Review Actions
    fun submitReview(name: String, feedback: String, rating: Int) {
        viewModelScope.launch {
            if (name.isEmpty() || feedback.isEmpty()) {
                _toastMessage.value = "Please complete the reviewer name and feedback"
                return@launch
            }
            val user = _currentUser.value
            val isAutoApproved = user?.role == "ADMIN"
            val review = Review(
                customerName = name.trim(),
                feedback = feedback.trim(),
                rating = rating,
                isApproved = isAutoApproved
            )
            repository.insertReview(review)
            _toastMessage.value = if (isAutoApproved) "Review added!" else "Thank you! Your testimonial has been submitted for approval."
        }
    }

    fun approveReview(review: Review) {
        viewModelScope.launch {
            val updated = review.copy(isApproved = true)
            repository.updateReview(updated)
            _toastMessage.value = "Review approved for presentation"
        }
    }

    fun deleteReview(id: Int) {
        viewModelScope.launch {
            repository.deleteReview(id)
            _toastMessage.value = "Review cleared"
        }
    }

    // Article Actions
    fun addArticle(title: String, category: String, content: String) {
        viewModelScope.launch {
            if (title.isEmpty() || content.isEmpty()) {
                _toastMessage.value = "Please specify high value article details"
                return@launch
            }
            val article = Article(title = title, category = category, content = content)
            repository.insertArticle(article)
            _toastMessage.value = "New health wisdom published!"
        }
    }

    fun deleteArticle(id: Int) {
        viewModelScope.launch {
            repository.deleteArticle(id)
            _toastMessage.value = "Wisdom article removed"
        }
    }

    // Contact Actions
    fun submitEnquiry(name: String, email: String, message: String) {
        viewModelScope.launch {
            if (name.isEmpty() || email.isEmpty() || message.isEmpty()) {
                _toastMessage.value = "Please complete contact details"
                return@launch
            }
            val contact = Contact(name = name, email = email, message = message)
            repository.insertContact(contact)
            _toastMessage.value = "Your health enquiry submitted! We will contact you or click the WhatsApp button to chat."
        }
    }

    fun deleteContact(id: Int) {
        viewModelScope.launch {
            repository.deleteContact(id)
            _toastMessage.value = "Enquiry cleared"
        }
    }

    // Gallery Actions
    fun addGalleryItem(title: String, category: String, description: String) {
        viewModelScope.launch {
            if (title.isEmpty()) {
                _toastMessage.value = "Gallery items require a title"
                return@launch
            }
            val item = GalleryItem(title = title, category = category, description = description)
            repository.insertGalleryItem(item)
            _toastMessage.value = "Gallery item added successfully"
        }
    }

    fun deleteGalleryItem(id: Int) {
        viewModelScope.launch {
            repository.deleteGalleryItem(id)
            _toastMessage.value = "Gallery item removed"
        }
    }

    // --- SORTING AND FILTER SETTERS ---
    fun updatePriceSort(sort: String) {
        _selectedPriceSort.value = sort
    }

    fun updateRatingFilter(rating: Int) {
        _selectedRatingFilter.value = rating
    }

    // --- FAVORITE / WISHLIST MANAGEMENT ---
    fun toggleWishlist(itemId: Int) {
        val current = _wishlistIds.value.toMutableSet()
        if (current.contains(itemId)) {
            current.remove(itemId)
            _toastMessage.value = "Removed from Favorites"
        } else {
            current.add(itemId)
            _toastMessage.value = "Added to Favorites!"
        }
        _wishlistIds.value = current
    }

    // --- CART SYSTEM AND MATHEMATICS ---
    fun addToCart(item: MenuItem) {
        val current = _cartItems.value.toMutableMap()
        val count = current[item] ?: 0
        current[item] = count + 1
        _cartItems.value = current
        _toastMessage.value = "Added 1 ${item.name} to Plate"
    }

    fun removeFromCart(item: MenuItem) {
        val current = _cartItems.value.toMutableMap()
        val count = current[item] ?: 0
        if (count > 1) {
            current[item] = count - 1
            _toastMessage.value = "Removed 1 ${item.name} from Plate"
        } else {
            current.remove(item)
            _toastMessage.value = "Removed ${item.name} from Plate"
        }
        _cartItems.value = current
    }

    fun updateCartQuantity(item: MenuItem, qty: Int) {
        val current = _cartItems.value.toMutableMap()
        if (qty <= 0) {
            current.remove(item)
            _toastMessage.value = "Removed ${item.name} from Plate"
        } else {
            current[item] = qty
        }
        _cartItems.value = current
    }

    fun clearCart() {
        _cartItems.value = emptyMap()
        _appliedCoupon.value = null
    }

    fun getCartSubtotal(): Double {
        return _cartItems.value.entries.sumOf { it.key.price * it.value }
    }

    fun getCartTotalDiscount(): Double {
        val subtotal = getCartSubtotal()
        val coupon = _appliedCoupon.value ?: return 0.0
        return (subtotal * (coupon.discountPercent / 100.0))
    }

    fun getDeliveryFee(): Double {
        val subtotal = getCartSubtotal()
        if (subtotal == 0.0) return 0.0
        return if (subtotal > 300.0) 0.0 else 40.0 // Free delivery for orders above ₹300
    }

    fun getCartTax(): Double {
        return (getCartSubtotal() - getCartTotalDiscount()) * 0.05 // 5% GST on organic food
    }

    fun getCartGrandTotal(): Double {
        val subtotal = getCartSubtotal()
        if (subtotal == 0.0) return 0.0
        val discount = getCartTotalDiscount()
        val delivery = getDeliveryFee()
        val tax = getCartTax()
        return (subtotal - discount + delivery + tax)
    }

    // --- COUPONS INTEGRATION ---
    fun applyCouponCode(code: String): Boolean {
        val normalized = code.trim().uppercase()
        if (normalized == "WELCOME50") {
            return applyCoupon(Coupon("WELCOME50", 50.0, 100.0, "Special 50% Welcome discount on organic meals"))
        } else if (normalized == "PADAYALGOLD") {
            return applyCoupon(Coupon("PADAYALGOLD", 20.0, 250.0, "Luxury 20% savings on signature masterclasses"))
        } else if (normalized == "RAWJOY") {
            return applyCoupon(Coupon("RAWJOY", 15.0, 150.0, "Delicious 15% discount on raw vegan spreads"))
        } else {
            _toastMessage.value = "Promo Code '$code' is not valid!"
            return false
        }
    }

    private fun applyCoupon(coupon: Coupon): Boolean {
        val subtotal = getCartSubtotal()
        if (subtotal < coupon.minSpend) {
            _toastMessage.value = "Min spend of ₹${coupon.minSpend} required for code ${coupon.code}"
            return false
        }
        _appliedCoupon.value = coupon
        _toastMessage.value = "Promo Code ${coupon.code} applied! Discount: ${coupon.discountPercent}%"
        return true
    }

    fun removeCoupon() {
        _appliedCoupon.value = null
        _toastMessage.value = "Coupon removed"
    }

    // --- ORDERS AND SCHEDULER Simulating Real-time status map ---
    val allOrders: StateFlow<List<Order>> = repository.allOrders
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val customerOrders: StateFlow<List<Order>> = _currentUser.flatMapLatest { user ->
        if (user == null) flowOf(emptyList())
        else if (user.role == "ADMIN") repository.allOrders
        else repository.getOrdersForEmail(user.email)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun checkoutCart(address: String, paymentMethod: String) {
        val user = _currentUser.value
        if (user == null) {
            _toastMessage.value = "Please register or log in to complete your purchase"
            return
        }
        val subtotal = getCartSubtotal()
        if (subtotal <= 0.0) {
            _toastMessage.value = "Your checkout cart is empty"
            return
        }

        val couponCode = _appliedCoupon.value?.code ?: ""
        val discountPercent = _appliedCoupon.value?.discountPercent ?: 0.0
        val discountDesc = if (couponCode.isNotEmpty()) "$discountPercent% with $couponCode" else ""
        val grandTotal = getCartGrandTotal()
        val summary = _cartItems.value.entries.joinToString(", ") { "${it.key.name} x ${it.value}" }

        viewModelScope.launch {
            val order = Order(
                customerEmail = user.email,
                customerName = user.name,
                itemsSummary = summary,
                totalAmount = grandTotal,
                address = address.ifEmpty { "118 Green Leaf Meadows, Coimbatore" },
                paymentMethod = paymentMethod,
                couponApplied = couponCode,
                discountDescription = discountDesc,
                status = "CONFIRMED"
            )
            repository.insertOrder(order)
            clearCart()
            _toastMessage.value = "Order placed! Preparing organic raw delicacies."

            // Automatically simulate tracking progression for the newly created order
            val freshOrders = repository.getOrdersForEmail(user.email).firstOrNull() ?: emptyList()
            val latest = freshOrders.maxByOrNull { it.timestamp }
            if (latest != null) {
                _activeTrackingOrder.value = latest
                startOrderTrackingSimulation(latest)
            }
        }
    }

    private fun startOrderTrackingSimulation(order: Order) {
        viewModelScope.launch {
            var currentOrder = order

            // Step 1: Preparing (after 4s)
            kotlinx.coroutines.delay(4000)
            currentOrder = currentOrder.copy(status = "PREPARING")
            repository.updateOrder(currentOrder)
            if (_activeTrackingOrder.value?.id == order.id) _activeTrackingOrder.value = currentOrder

            // Step 2: Packed (after 4s)
            kotlinx.coroutines.delay(4000)
            currentOrder = currentOrder.copy(status = "PACKED")
            repository.updateOrder(currentOrder)
            if (_activeTrackingOrder.value?.id == order.id) _activeTrackingOrder.value = currentOrder

            // Step 3: Out for Delivery (after 4s)
            kotlinx.coroutines.delay(4000)
            currentOrder = currentOrder.copy(status = "OUT_FOR_DELIVERY", distanceKm = 3.8)
            repository.updateOrder(currentOrder)
            if (_activeTrackingOrder.value?.id == order.id) _activeTrackingOrder.value = currentOrder

            // Interpolate Maps coordinates (rider moves closer to center)
            val steps = 5
            for (i in 1..steps) {
                kotlinx.coroutines.delay(2000)
                val ratio = i.toFloat() / steps.toFloat()
                val dist = 3.8 * (1.0 - ratio)
                // Bring offset back to 0 (home location)
                val currentOffsetLat = -0.8f + (0.8f * ratio)
                val currentOffsetLng = -0.8f + (0.8f * ratio)

                currentOrder = currentOrder.copy(
                    riderLatOffset = currentOffsetLat,
                    riderLngOffset = currentOffsetLng,
                    distanceKm = dist
                )
                repository.updateOrder(currentOrder)
                if (_activeTrackingOrder.value?.id == order.id) _activeTrackingOrder.value = currentOrder
            }

            // Step 4: Delivered
            kotlinx.coroutines.delay(1000)
            currentOrder = currentOrder.copy(status = "DELIVERED", distanceKm = 0.0)
            repository.updateOrder(currentOrder)
            if (_activeTrackingOrder.value?.id == order.id) _activeTrackingOrder.value = currentOrder
        }
    }

    fun selectActiveTrackingOrder(order: Order?) {
        _activeTrackingOrder.value = order
    }

    fun updateOrderStage(orderId: Int, newStage: String) {
        viewModelScope.launch {
            val dbOrder = repository.getOrderById(orderId)
            if (dbOrder != null) {
                val updated = dbOrder.copy(
                    status = newStage,
                    distanceKm = when (newStage) {
                        "CONFIRMED" -> 5.0
                        "PREPARING" -> 4.5
                        "PACKED" -> 4.0
                        "OUT_FOR_DELIVERY" -> 3.2
                        else -> 0.0
                    },
                    riderLatOffset = when (newStage) {
                        "CONFIRMED" -> -1.5f
                        "PREPARING" -> -1.2f
                        "PACKED" -> -1.0f
                        "OUT_FOR_DELIVERY" -> -0.6f
                        else -> 0.0f
                    },
                    riderLngOffset = when (newStage) {
                        "CONFIRMED" -> -1.5f
                        "PREPARING" -> -1.2f
                        "PACKED" -> -1.0f
                        "OUT_FOR_DELIVERY" -> -0.6f
                        else -> 0.0f
                    }
                )
                repository.updateOrder(updated)
                if (_activeTrackingOrder.value?.id == orderId) {
                    _activeTrackingOrder.value = updated
                }
                _toastMessage.value = "Order status changed to $newStage"
            }
        }
    }
}
