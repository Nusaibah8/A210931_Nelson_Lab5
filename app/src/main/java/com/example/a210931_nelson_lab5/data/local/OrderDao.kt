package com.example.a210931_nelson_lab5.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(order: OrderEntity) // insert() method [cite: 46]

    @Query("SELECT * FROM cupcake_orders ORDER BY id DESC")
    fun getAll(): Flow<List<OrderEntity>> // getAll() returning Flow<List<Entity>> [cite: 47]
}