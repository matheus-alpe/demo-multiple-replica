package com.example.demo_multiple_replica.api

import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RestController
import java.net.InetAddress

@RestController
class HelloController {
    private val log = LoggerFactory.getLogger(HelloController::class.java)

    @GetMapping("/hello")
    fun hello(@RequestHeader(value = "X-Correlation-Id", required = false) correlationId: String?): Map<String, String> {
        val host = InetAddress.getLocalHost().hostName
        log.info("hello invoked - pod={}", host)
        return mapOf(
            "message" to "Hello from $host",
            "correlationId" to (correlationId ?: "none")
        )
    }
}