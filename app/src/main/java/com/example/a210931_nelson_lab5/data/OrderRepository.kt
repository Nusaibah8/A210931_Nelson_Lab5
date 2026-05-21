package com.example.a210931_nelson_lab5.data

import com.example.a210931_nelson_lab5.data.local.OrderDao
import com.example.a210931_nelson_lab5.data.local.OrderEntity
import kotlinx.coroutines.flow.Flow

// Interface defining the repository methods
interface OrderRepository {
    fun getAllOrdersStream(): Flow<List<OrderEntity>>
    suspend fun insertOrder(order: OrderEntity)
}

// Implementation that connects to the DAO [cite: 55]
class OfflineOrderRepository(private val orderDao: OrderDao) : OrderRepository {
    override fun getAllOrdersStream(): Flow<List<OrderEntity>> = orderDao.getAll()
    override suspend fun insertOrder(order: OrderEntity) = orderDao.insert(order)
}