package com.example.demo_multiple_replica

import net.javacrumbs.shedlock.spring.annotation.EnableSchedulerLock
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableScheduling

@SpringBootApplication
@EnableScheduling
@EnableSchedulerLock(defaultLockAtMostFor = "PT30S")
class DemoMultipleReplicaApplication

fun main(args: Array<String>) {
	runApplication<DemoMultipleReplicaApplication>(*args)
}
