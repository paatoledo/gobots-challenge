package com.gobots.marketplace.service

import org.slf4j.LoggerFactory
import org.springframework.retry.annotation.Retryable
import org.springframework.retry.annotation.Backoff
import org.springframework.retry.annotation.Recover
import org.springframework.stereotype.Service
import org.springframework.web.client.RestTemplate

@Service
class WebhookHttpClient {

    private val rest = RestTemplate()
    private val log = LoggerFactory.getLogger(javaClass)

    @Retryable(
        value = [Exception::class],
        maxAttempts = 3,
        backoff = Backoff(delay = 3000)
    )
    fun send(url: String, payload: Map<String, Any>) {
        log.error("Sending webhook to $url")
        rest.postForObject(url, payload, String::class.java)
    }

    @Recover
    fun recover(e: Exception, url: String, payload: Map<String, Any>) {
        log.error("Webhook permanently failed after retries: $url")
    }
}
