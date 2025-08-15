package com.example.demo_multiple_replica.service

import org.redisson.api.RedissonClient
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import java.util.concurrent.TimeUnit

@Service
class LockingService(private val redissonClient: RedissonClient) {
    private val log = LoggerFactory.getLogger(LockingService::class.java)

    fun doWithLock(lockName: String = "demo:critical", action: () -> Unit) {
        val lock = redissonClient.getLock(lockName)

        if (lock.tryLock(5, 15, TimeUnit.SECONDS)) {
            try {
                log.info("Acquired distributed lock: {}", lockName)
                action()
            } finally {
                lock.unlock()
                log.info("Released distributed lock: {}", lockName)
            }
        } else {
            log.warn("Could not acquire distributed lock: {}", lockName)
        }
    }
}