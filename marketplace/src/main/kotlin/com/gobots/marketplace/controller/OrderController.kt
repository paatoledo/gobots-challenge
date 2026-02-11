package com.gobots.marketplace.controller

import com.gobots.marketplace.controller.dto.CreateOrderDTO
import com.gobots.marketplace.controller.dto.UpdateStatusDTO
import com.gobots.marketplace.model.Order
import com.gobots.marketplace.service.OrderServiceImpl
import io.swagger.v3.oas.annotations.Operation
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/orders")
class OrderController(

    private val service: OrderServiceImpl
) {

    @Operation(summary = "Create a new order")
    @PostMapping
    fun create(
        @Valid @RequestBody request: CreateOrderDTO
    ): Order {
        return service.create(request.storeId)
    }

    @Operation(summary = "Get order details by ID")
    @GetMapping("/{id}")
    fun get(
        @PathVariable id: String
    ): Order {
        return service.getById(id)
    }

    @Operation(summary = "Update order status")
    @PatchMapping("/{id}/status")
    fun update(
        @PathVariable id: String,
        @Valid @RequestBody request: UpdateStatusDTO
    ): Order {
        return service.updateStatus(id, request.status)
    }
}

