package com.restostock.inventory.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * This is the real on-device SQLite database. It lives in the app's private
 * storage on the phone (/data/data/com.restostock.inventory/databases/) —
 * exactly like any other native Android app's data, not browser storage.
 * It survives app restarts, phone restarts, and does not require internet.
 */
@Database(entities = [InventoryItem::class, StockTransaction::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun inventoryDao(): InventoryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "resto_stock_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
