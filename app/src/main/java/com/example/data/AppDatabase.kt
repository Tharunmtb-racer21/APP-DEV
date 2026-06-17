package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        User::class,
        MenuItem::class,
        Reservation::class,
        Review::class,
        Article::class,
        Contact::class,
        GalleryItem::class,
        Order::class,
        Coupon::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun menuItemDao(): MenuItemDao
    abstract fun reservationDao(): ReservationDao
    abstract fun reviewDao(): ReviewDao
    abstract fun articleDao(): ArticleDao
    abstract fun contactDao(): ContactDao
    abstract fun galleryItemDao(): GalleryItemDao
    abstract fun orderDao(): OrderDao
    abstract fun couponDao(): CouponDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "padayal_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
