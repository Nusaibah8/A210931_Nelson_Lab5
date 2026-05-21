package com.example.a210931_nelson_lab5.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [OrderEntity::class], version = 1, exportSchema = false)
abstract class CupcakeDatabase : RoomDatabase() {

    abstract fun orderDao(): OrderDao // Includes your DAO [cite: 51]

    companion object {
        @Volatile
        private var Instance: CupcakeDatabase? = null

        fun getDatabase(context: Context): CupcakeDatabase {
            // Singleton instance implementation [cite: 50]
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    CupcakeDatabase::class.java,
                    "cupcake_database"
                )
                    .build().also { Instance = it }
            }
        }
    }
}