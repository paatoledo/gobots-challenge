package com.gobots.marketplace.repository

import com.gobots.marketplace.model.Order
import org.springframework.stereotype.Repository

@Repository
class OrderRepository {

    private val storage = mutableMapOf<String, Order>()

    fun save(order: Order) {
        storage[order.id] = order
    }

    fun findById(id: String): Order? {
        return storage[id]
    }
}