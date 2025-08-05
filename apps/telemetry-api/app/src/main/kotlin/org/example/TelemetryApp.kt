package org.example

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class TelemetryApp

fun main(args: Array<String>) {
    runApplication<TelemetryApp>(*args)
}
