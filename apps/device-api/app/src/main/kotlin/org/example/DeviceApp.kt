package org.example

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DeviceApp

fun main(args: Array<String>) {
    runApplication<DeviceApp>(*args)
}
