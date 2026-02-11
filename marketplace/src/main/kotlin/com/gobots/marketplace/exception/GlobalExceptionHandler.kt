package com.gobots.marketplace.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(Exception::class)
    fun handleGeneric(ex: Exception): ResponseEntity<ApiError> {

        val body = ApiError(
            error = "INTERNAL_ERROR",
            message = ex.message ?: "Unexpected error"
        )

        return ResponseEntity(body, HttpStatus.INTERNAL_SERVER_ERROR)

    }

}