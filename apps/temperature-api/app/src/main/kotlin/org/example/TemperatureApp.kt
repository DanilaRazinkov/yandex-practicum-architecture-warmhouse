package org.example

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class TemperatureApp

fun main(args: Array<String>) {
    runApplication<TemperatureApp>(*args)
}
