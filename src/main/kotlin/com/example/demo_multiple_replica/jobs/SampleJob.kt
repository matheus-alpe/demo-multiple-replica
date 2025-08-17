package com.example.demo_multiple_replica.jobs

import com.example.demo_multiple_replica.service.LockingService
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock
import org.slf4j.LoggerFactory
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component
import java.time.Duration
import kotlin.random.Random

@Component
class SampleJob(private val lockingService: LockingService) {
    private val log = LoggerFactory.getLogger(SampleJob::class.java)

    @Scheduled(fixedDelayString = "\${jobs.sample.fixedDelay:10000}")
    @SchedulerLock(name = "sampleJob")
    fun run() {
        lockingService.doWithLock("sampleJob:lock") {
            log.info("Sample job is running with distributed lock")
            try {
                val randomValue = Random.nextInt(5, 11)
                Thread.sleep(Duration.ofSeconds(randomValue.toLong()).toMillis()) // Simulate a long-running task
            } catch (e: InterruptedException) {
                Thread.currentThread().interrupt()
                log.error("Sample job interrupted", e)
            }
            log.info("Sample job completed with distributed lock")
        }
    }
}