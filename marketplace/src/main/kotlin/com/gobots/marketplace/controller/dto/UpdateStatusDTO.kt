package com.gobots.marketplace.controller.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank

data class UpdateStatusDTO(

    @field:NotBlank(message = "status is required")
    @field:Schema(
        description = "New status of the order",
        example = "SHIPPED"
    )
    val status: String
)
