package com.gobots.receiver.controller.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank

@Schema(description = "Webhook event received from marketplace")
data class EventDTO(

    @field:NotBlank
    @field:Schema(
        description = "TESTE",
        example = "orderId.created"
    )
    val eventId: String,

    @field:NotBlank
    @field:Schema(
        description = "Type of event triggered",
        example = "order.created"
    )
    val event: String,

    @field:NotBlank
    @field:Schema(
        description = "Order identifier",
        example = "d413e812-4b9e-414c-a577-a790fe098d58"
    )
    val orderId: String,

    @field:NotBlank
    @field:Schema(
        description = "Store identifier",
        example = "store-123"
    )
    val storeId: String,

    @field:Schema(
        description = "Timestamp when event was generated",
        example = "2026-02-07T18:21:39.654618Z"
    )
    val timestamp: String
)
