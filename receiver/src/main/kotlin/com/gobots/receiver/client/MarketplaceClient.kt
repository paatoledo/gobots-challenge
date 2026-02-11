package com.gobots.receiver.client

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component
import org.springframework.web.client.RestTemplate

@Component
class MarketplaceClient {

    @Value("\${marketplace.api.url}")
    private lateinit var marketplaceUrl: String

    private val rest = RestTemplate()

    fun getOrder(orderId: String): String {

        return try {
            rest.getForObject(
                "$marketplaceUrl/orders/$orderId",
                String::class.java
            ) ?: throw RuntimeException("Empty response from marketplace")

        } catch (ex: Exception) {
            throw RuntimeException("Failed to fetch order $orderId", ex)
        }
    }
}