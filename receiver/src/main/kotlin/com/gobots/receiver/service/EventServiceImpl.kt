package com.gobots.receiver.service

import com.fasterxml.jackson.databind.ObjectMapper
import com.gobots.receiver.client.MarketplaceClient
import com.gobots.receiver.domain.ReceiverResult
import com.gobots.receiver.controller.dto.EventDTO
import com.gobots.receiver.entity.EventEntity
import com.gobots.receiver.repository.EventRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class EventServiceImpl(

    private val eventRepository: EventRepository,
    private val marketplaceClient: MarketplaceClient
) {

    private val log = LoggerFactory.getLogger(javaClass)
    private val objectMapper = ObjectMapper()

    fun process(event: EventDTO): ReceiverResult {

        val eventId = event.eventId

        if (eventRepository.existsByEventId(eventId)) {
            return ReceiverResult.DUPLICATED
        }

        val orderSnapshot = marketplaceClient.getOrder(event.orderId)

        val enrichedPayload = """
            {
                "event": ${objectMapper.writeValueAsString(event)},
                "orderSnapshot": $orderSnapshot
            }
        """.trimIndent()

        val entity = EventEntity(
            eventId = eventId,
            eventType = event.event,
            payload = enrichedPayload
        )

        eventRepository.save(entity)

        log.info("Event processed successfully: $eventId")

        return ReceiverResult.PROCESSED
    }
}