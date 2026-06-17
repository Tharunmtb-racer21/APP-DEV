package com.example.data

import android.content.Context
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers

class PadayalRepository(private val db: AppDatabase) {

    val allMenuItems: Flow<List<MenuItem>> = db.menuItemDao().getAllMenuItems()
    val allReservations: Flow<List<Reservation>> = db.reservationDao().getAllReservations()
    val allReviews: Flow<List<Review>> = db.reviewDao().getAllReviews()
    val approvedReviews: Flow<List<Review>> = db.reviewDao().getApprovedReviews()
    val allArticles: Flow<List<Article>> = db.articleDao().getAllArticles()
    val allContacts: Flow<List<Contact>> = db.contactDao().getAllContacts()
    val allGalleryItems: Flow<List<GalleryItem>> = db.galleryItemDao().getAllGalleryItems()
    val allOrders: Flow<List<Order>> = db.orderDao().getAllOrders()
    val allCoupons: Flow<List<Coupon>> = db.couponDao().getAllCoupons()

    fun getOrdersForEmail(email: String): Flow<List<Order>> {
        return db.orderDao().getOrdersByEmail(email)
    }

    suspend fun getOrderById(id: Int): Order? = withContext(Dispatchers.IO) {
        db.orderDao().getOrderById(id)
    }

    suspend fun insertOrder(order: Order) = withContext(Dispatchers.IO) {
        db.orderDao().insertOrder(order)
    }

    suspend fun updateOrder(order: Order) = withContext(Dispatchers.IO) {
        db.orderDao().updateOrder(order)
    }

    suspend fun deleteOrder(id: Int) = withContext(Dispatchers.IO) {
        db.orderDao().deleteOrderById(id)
    }

    suspend fun insertCoupon(coupon: Coupon) = withContext(Dispatchers.IO) {
        db.couponDao().insertCoupon(coupon)
    }

    suspend fun deleteCoupon(code: String) = withContext(Dispatchers.IO) {
        db.couponDao().deleteCouponByCode(code)
    }

    fun getReservationsForEmail(email: String): Flow<List<Reservation>> {
        return db.reservationDao().getReservationsByEmail(email)
    }

    suspend fun getUserByEmail(email: String): User? = withContext(Dispatchers.IO) {
        db.userDao().getUserByEmail(email)
    }

    suspend fun insertUser(user: User) = withContext(Dispatchers.IO) {
        db.userDao().insertUser(user)
    }

    suspend fun insertMenuItem(item: MenuItem) = withContext(Dispatchers.IO) {
        db.menuItemDao().insertMenuItem(item)
    }

    suspend fun updateMenuItem(item: MenuItem) = withContext(Dispatchers.IO) {
        db.menuItemDao().updateMenuItem(item)
    }

    suspend fun deleteMenuItem(id: Int) = withContext(Dispatchers.IO) {
        db.menuItemDao().deleteMenuItemById(id)
    }

    suspend fun insertReservation(reservation: Reservation) = withContext(Dispatchers.IO) {
        db.reservationDao().insertReservation(reservation)
    }

    suspend fun updateReservation(reservation: Reservation) = withContext(Dispatchers.IO) {
        db.reservationDao().updateReservation(reservation)
    }

    suspend fun deleteReservation(id: Int) = withContext(Dispatchers.IO) {
        db.reservationDao().deleteReservationById(id)
    }

    suspend fun insertReview(review: Review) = withContext(Dispatchers.IO) {
        db.reviewDao().insertReview(review)
    }

    suspend fun updateReview(review: Review) = withContext(Dispatchers.IO) {
        db.reviewDao().updateReview(review)
    }

    suspend fun deleteReview(id: Int) = withContext(Dispatchers.IO) {
        db.reviewDao().deleteReviewById(id)
    }

    suspend fun insertArticle(article: Article) = withContext(Dispatchers.IO) {
        db.articleDao().insertArticle(article)
    }

    suspend fun deleteArticle(id: Int) = withContext(Dispatchers.IO) {
        db.articleDao().deleteArticleById(id)
    }

    suspend fun insertContact(contact: Contact) = withContext(Dispatchers.IO) {
        db.contactDao().insertContact(contact)
    }

    suspend fun deleteContact(id: Int) = withContext(Dispatchers.IO) {
        db.contactDao().deleteContactById(id)
    }

    suspend fun insertGalleryItem(item: GalleryItem) = withContext(Dispatchers.IO) {
        db.galleryItemDao().insertGalleryItem(item)
    }

    suspend fun deleteGalleryItem(id: Int) = withContext(Dispatchers.IO) {
        db.galleryItemDao().deleteGalleryItemById(id)
    }

    suspend fun seedDatabaseIfEmpty() = withContext(Dispatchers.IO) {
        // Seed default Admin user
        val adminUser = db.userDao().getUserByEmail("admin@padayal.com")
        if (adminUser == null) {
            db.userDao().insertUser(
                User("admin@padayal.com", "Director Padayal", "ADMIN", "+919876543210")
            )
        }

        // Seed default Customer user
        val defaultCustomer = db.userDao().getUserByEmail("guest@padayal.com")
        if (defaultCustomer == null) {
            db.userDao().insertUser(
                User("guest@padayal.com", "Jane Doe", "CUSTOMER", "+123456789")
            )
        }

        // Seed default Menu Items
        val menuList = db.menuItemDao().getAllMenuItems().firstOrNull() ?: emptyList()
        if (menuList.isEmpty()) {
            val starterDishes = listOf(
                MenuItem(
                    name = "Banana Stem Pepper Salad",
                    category = "Starters",
                    description = "Finely diced tender banana stem (rich in fiber) tossed with raw green peas, organic lime juice, crushed black pepper, and Himalayan pink salt. Highly therapeutic for kidneys.",
                    price = 140.00,
                    isAvailable = true,
                    imageUrl = "https://images.unsplash.com/photo-1540420773420-3366772f4999?w=400&auto=format&fit=crop&q=60",
                    preparationTime = "8 mins"
                ),
                MenuItem(
                    name = "Sprouted Moong Honey Pot",
                    category = "Starters",
                    description = "Freshly germinated green gram sprouts with sweet pomegranate kernels, crisp cucumber cubes, and a light dressing of forest-extracted organic honey and ginger.",
                    price = 120.00,
                    isAvailable = true,
                    imageUrl = "https://images.unsplash.com/photo-1505576399279-565b52d4ac71?w=400&auto=format&fit=crop&q=60",
                    preparationTime = "5 mins"
                )
            )

            val mainCourseDishes = listOf(
                MenuItem(
                    name = "Zucchini Pad Thai Noodles",
                    category = "Main Course",
                    description = "Freshly cut spirals of zucchini and carrot ribbon 'noodles', loaded with green beans, red bell pepper, and purple cabbage, tossed in dynamic cold-pressed almond butter sauce.",
                    price = 220.00,
                    isAvailable = true,
                    imageUrl = "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=400&auto=format&fit=crop&q=60",
                    preparationTime = "12 mins"
                ),
                MenuItem(
                    name = "Clay Pot Coconut Rice",
                    category = "Main Course",
                    description = "Grated soft organic raw rice-flakes (poha) soaked in fresh cold-pressed coconut milk, flavored with grated coconut, cashew bits, ginger, and raw mustard seeds.",
                    price = 180.00,
                    isAvailable = true,
                    imageUrl = "https://images.unsplash.com/photo-1534422298391-e4f8c172dddb?w=400&auto=format&fit=crop&q=60",
                    preparationTime = "10 mins"
                ),
                MenuItem(
                    name = "Mixed Herb Aval Puliyodharai",
                    category = "Main Course",
                    description = "Raw red rice flakes prepared with a tangy paste of soaked tamarind pulp, organic ginger, ground peanut butter, and hand-plucked curry leaves. Traditional raw feast.",
                    price = 160.00,
                    isAvailable = true,
                    imageUrl = "https://images.unsplash.com/photo-1546069901-ba9599a7e63c?w=400&auto=format&fit=crop&q=60",
                    preparationTime = "10 mins"
                )
            )

            val dessertDishes = listOf(
                MenuItem(
                    name = "Natural Beetroot Halwa",
                    category = "Desserts",
                    description = "Finely grated raw juicy beetroots kneaded with pure cold-pressed coconut milk, sweet organic date syrup, scented with crushed cardamom, and loaded with sprouted cashew nuts.",
                    price = 110.00,
                    isAvailable = true,
                    imageUrl = "https://images.unsplash.com/photo-1563729784474-d77dbb933a9e?w=400&auto=format&fit=crop&q=60",
                    preparationTime = "10 mins"
                ),
                MenuItem(
                    name = "Royal Dry Fruit Kheer",
                    category = "Desserts",
                    description = "Concentrated homemade almond milk blended with soft soaked black raisins, dates paste, raw banana cubes, and premium crushed pistachios. Delicious wellness elixir.",
                    price = 130.00,
                    isAvailable = true,
                    imageUrl = "https://images.unsplash.com/photo-1511690656952-34342bb7c2f2?w=400&auto=format&fit=crop&q=60",
                    preparationTime = "10 mins"
                )
            )

            val beverageDishes = listOf(
                MenuItem(
                    name = "Herbal Mint Booster Cooler",
                    category = "Beverages",
                    description = "Cold blended organic country-mint leaves, sweet basil seeds, native lemon juice, raw honey, and freshly crushed ginger root. Ultimate refreshing detoxifier.",
                    price = 80.00,
                    isAvailable = true,
                    imageUrl = "https://images.unsplash.com/photo-1497534446932-c925b458314e?w=400&auto=format&fit=crop&q=60",
                    preparationTime = "5 mins"
                ),
                MenuItem(
                    name = "Vetiver Carrot Energizer",
                    category = "Beverages",
                    description = "Fresh vital carrot juice infused with aromatic vetiver grass extract, organic raw palm sugar, and a mild touch of cardamom powder.",
                    price = 90.00,
                    isAvailable = true,
                    imageUrl = "https://images.unsplash.com/photo-1613478223719-2ab802602423?w=400&auto=format&fit=crop&q=60",
                    preparationTime = "6 mins"
                )
            )

            (starterDishes + mainCourseDishes + dessertDishes + beverageDishes).forEach {
                db.menuItemDao().insertMenuItem(it)
            }
        }

        // Seed default Articles
        val articleList = db.articleDao().getAllArticles().firstOrNull() ?: emptyList()
        if (articleList.isEmpty()) {
            db.articleDao().insertArticle(
                Article(
                    title = "The Magic of No Oil No Boil Cooking",
                    category = "Philosophy",
                    content = "Padayal philosophy believes that food is the primary medicine. When we boil elements past 118°F (48°C), we fully denature vital water-soluble vitamins, live minerals, and digestive enzymes that support high cell regeneration. Heating breaks the structure of complex organic trace carbohydrates. Uncooked raw foods preserve 100% of the cosmic energy (Prana) stored in them. Eating uncooked, organic recipes allows our cellular structure to digest nutrients directly, reducing heavy fatigue and enhancing spiritual clarity."
                )
            )
            db.articleDao().insertArticle(
                Article(
                    title = "Plants Lipids VS Boiling Oils",
                    category = "Ingredients",
                    content = "Conventional cooking uses deep-frying oils that oxidize under high-temperature pans into trans-fats, clogging arteries and leading to chronic cholesterol accumulations. In the Padayal No Oil kitchen, we replace heated oils completely with raw fats sourced directly from mother nature: fresh grated coconut kernel, cashew milk, high-quality almond meal, sesame extracts, and seeds. These raw fats nourish the brain, keep the skin radiant, and keep the coronary vessels elastic and free."
                )
            )
            db.articleDao().insertArticle(
                Article(
                    title = "Fiber-Rich Living & Banana Spherules",
                    category = "Healthy Tips",
                    content = "Banana stem contains an exceptional concentration of insoluble dietary fibers that clear systemic congestion instantly. Consuming a daily bowl of banana stem salad or raw stem juice dissolves calcium oxalate crystals and acts as an ultimate diuretic. It keeps blood pressure stable and controls insulin metrics efficiently."
                )
            )
        }

        // Seed default Reviews
        val reviewList = db.reviewDao().getAllReviews().firstOrNull() ?: emptyList()
        if (reviewList.isEmpty()) {
            db.reviewDao().insertReview(
                Review(
                    customerName = "Anna Swamy",
                    feedback = "Unbelievable! I never thought uncooked raw Beetroot Halwa could taste five times better than cooked halwa. No oil, no feeling of heavy sleepiness afterwards. My body felt instantly energized!",
                    rating = 5,
                    isApproved = true
                )
            )
            db.reviewDao().insertReview(
                Review(
                    customerName = "Dr. Karthik S.",
                    feedback = "As a cardiologist, I highly endorse the Padayal raw lifestyle. This is a game changer for diabetes and heart patients. The Banana Stem Salad is a masterclass in healing.",
                    rating = 5,
                    isApproved = true
                )
            )
            db.reviewDao().insertReview(
                Review(
                    customerName = "Rachel Green",
                    feedback = "Mint cooler is absolute heaven on a hot day. The concept is pure and beautifully executed in terms of flavors.",
                    rating = 4,
                    isApproved = true
                )
            )
        }

        // Seed default Gallery
        val galleryList = db.galleryItemDao().getAllGalleryItems().firstOrNull() ?: emptyList()
        if (galleryList.isEmpty()) {
            db.galleryItemDao().insertGalleryItem(
                GalleryItem(
                    title = "Padayal Signature Platter",
                    category = "Dishes",
                    description = "Our classic raw organic dining platter featuring Banana Stem Salad, Beetroot Halwa, Herbal soup, and spiced coconut flakes."
                )
            )
            db.galleryItemDao().insertGalleryItem(
                GalleryItem(
                    title = "Lush Wellness Garden",
                    category = "Interior",
                    description = "Our premium dining room designed with hanging natural climbers, earthy clay pots, and hand-carved mahogany accents."
                )
            )
            db.galleryItemDao().insertGalleryItem(
                GalleryItem(
                    title = "Organic Farming Talk",
                    category = "Events",
                    description = "Weekly community get-gather on self-sustainable lifestyle, native seed conservation, and enzyme therapy."
                )
            )
        }

        // Seed default promotional Coupons
        val couponList = db.couponDao().getAllCoupons().firstOrNull() ?: emptyList()
        if (couponList.isEmpty()) {
            db.couponDao().insertCoupon(Coupon("WELCOME50", 50.0, 5.0, "Special 50% Welcome discount on organic meals"))
            db.couponDao().insertCoupon(Coupon("PADAYALGOLD", 20.0, 15.0, "Luxury 20% savings on signature masterclasses"))
            db.couponDao().insertCoupon(Coupon("RAWJOY", 15.0, 10.0, "Delicious 15% discount on raw vegan spreads"))
        }
    }
}
