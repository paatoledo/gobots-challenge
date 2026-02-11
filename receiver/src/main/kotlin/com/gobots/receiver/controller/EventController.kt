package com.gobots.receiver.controller

import com.gobots.receiver.domain.ReceiverResult
import com.gobots.receiver.controller.dto.EventDTO
import com.gobots.receiver.service.EventServiceImpl
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/events")
class EventController(

    private val service: EventServiceImpl

) {
    @PostMapping
    fun receive(@RequestBody event: EventDTO): ResponseEntity<String> {

        val result = service.process(event)

        return when (result) {
            ReceiverResult.PROCESSED ->
                ResponseEntity.ok("Event Processed")

            ReceiverResult.DUPLICATED ->
                ResponseEntity.status(409).body("Event Duplicated")
        }
    }
}