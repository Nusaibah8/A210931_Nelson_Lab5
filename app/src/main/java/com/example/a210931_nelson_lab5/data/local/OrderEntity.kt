package com.example.a210931_nelson_lab5.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cupcake_orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val quantity: Int,
    val flavor: String,
    val date: String,
    val price: String
)