package com.gobots.marketplace.controller.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty

data class WebhookDTO(

    @field:NotEmpty(message = "storeId cannot be empty")
    @field:Schema(
        description = "Store identifier that will receive events",
        example = "store-123"
    )
    val storeId: String,

    @field:NotBlank(message = "callbackUrl is required")
    @field:Schema(
        description = "URL where events will be sent",
        example = "http://localhost:8081/events"
    )
    val callbackUrl: String
)
