package com.gobots.marketplace.dispatcher

import com.gobots.marketplace.model.Order
import com.gobots.marketplace.repository.WebhookRepository
import com.gobots.marketplace.service.WebhookHttpClient
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Component
import java.time.Instant
import java.util.UUID

@Component
class WebhookDispatcher(

    private val webhookRepository: WebhookRepository,
    private val webhookHttpClient: WebhookHttpClient
) {

    @Async
    fun dispatch(eventId: String,event: String, order: Order) {

        val webhooks = webhookRepository.findByStore(order.storeId)

        webhooks.forEach {

            val payload = mapOf(
                "eventId" to eventId,
                "event" to event,
                "orderId" to order.id,
                "storeId" to order.storeId,
                "timestamp" to Instant.now().toString()
            )

            webhookHttpClient.send(it.callbackUrl, payload)
        }
    }
}