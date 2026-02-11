package com.gobots.marketplace.controller.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank

data class CreateOrderDTO(

    @field:NotBlank(message = "storeId is required")
    @field:Schema(
        description = "store identifier that owns the order",
        example = "store-123"
    )
    val storeId: String
)
