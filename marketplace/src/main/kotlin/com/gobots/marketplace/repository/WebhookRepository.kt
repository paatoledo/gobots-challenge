package com.gobots.marketplace.repository

import com.gobots.marketplace.model.Webhook
import org.springframework.cache.annotation.Cacheable
import org.springframework.stereotype.Repository

@Repository
class WebhookRepository {

    private val storage = mutableListOf<Webhook>()

    fun save(webhook: Webhook) {
        storage.add(webhook)
    }

    @Cacheable("webhooksByStore")
    fun findByStore(storeId: String): List<Webhook> {
        return storage.filter { storeId in it.storeId }
    }
}