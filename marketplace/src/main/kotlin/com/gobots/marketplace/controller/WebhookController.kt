package com.gobots.marketplace.controller

import com.gobots.marketplace.controller.dto.WebhookDTO
import com.gobots.marketplace.model.Webhook
import com.gobots.marketplace.repository.WebhookRepository
import io.swagger.v3.oas.annotations.Operation
import org.springframework.cache.annotation.CacheEvict
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/webhooks")
class WebhookController(
    private val repository: WebhookRepository
) {

    @CacheEvict(value = ["webhooksByStore"], allEntries = true)
    @Operation(summary = "Register webhook listener")
    @PostMapping
    fun create(@RequestBody request: WebhookDTO) {
        val webhook = Webhook(
            storeId = request.storeId,
            callbackUrl = request.callbackUrl
        )

        repository.save(webhook)
    }
}
