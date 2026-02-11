package com.gobots.receiver.repository

import com.gobots.receiver.entity.EventEntity
import org.springframework.data.jpa.repository.JpaRepository

interface EventRepository : JpaRepository<EventEntity, Long> {

    fun existsByEventId(eventId: String): Boolean
}