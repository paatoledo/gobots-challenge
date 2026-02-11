package com.gobots.marketplace.service

import com.gobots.marketplace.dispatcher.WebhookDispatcher
import com.gobots.marketplace.model.Order
import com.gobots.marketplace.repository.OrderRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class OrderServiceImpl(
    private val orderRepository: OrderRepository,
    private val dispatcher: WebhookDispatcher
) {

    fun create(storeId: String): Order {

        val order = Order(
            id = UUID.randomUUID().toString(),
            storeId = storeId,
            status = "CREATED"
        )

        orderRepository.save(order)

        val eventId = UUID.randomUUID().toString()

        dispatcher.dispatch(
            eventId = eventId,
            event = "order.created",
            order = order
        )

        return order
    }

    fun updateStatus(id: String, status: String): Order {

        val order = orderRepository.findById(id)
            ?: throw RuntimeException("Order not found")

        order.status = status

        orderRepository.save(order)

        if (status == "PAID") {

            val eventId = UUID.randomUUID().toString()

            dispatcher.dispatch(
                eventId = eventId,
                event = "order.paid",
                order = order
            )
        }

        return order
    }

    fun getById(id: String): Order {
        return orderRepository.findById(id)
            ?: throw RuntimeException("Order not found")
    }
}