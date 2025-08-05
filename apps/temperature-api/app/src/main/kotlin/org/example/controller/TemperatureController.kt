package org.example.controller

import org.example.model.TemperatureResponse
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.ZonedDateTime

@RestController
@RequestMapping("/temperature")
class TemperatureController {

    @GetMapping
    fun loadTemperature(
        @RequestParam location: String?,
    ): ResponseEntity<TemperatureResponse> {
        return ResponseEntity.ok(generateTemperatureResponse(location = location))
    }

    @GetMapping("/{id}")
    fun loadTemperatureById(
        @PathVariable id: String,
    ): ResponseEntity<TemperatureResponse> {
        return ResponseEntity.ok(generateTemperatureResponse(id))
    }

    private fun generateTemperatureResponse(id: String? = null, location: String? = null): TemperatureResponse {
        val value = 18.0 + (System.nanoTime() % 10) + (System.nanoTime() % 100) / 100.0

        // Determine location based on sensor ID if not provided
        val resolvedLocation = location?.let {
            when (id) {
                "1" -> "Living Room"
                "2" -> "Bedroom"
                "3" -> "Kitchen"
                else -> "Unknown"
            }
        }

        // Determine sensor ID based on location if not provided
        val resolvedSensorId = id?.let {
            when (resolvedLocation) {
                "Living Room" -> "1"
                "Bedroom" -> "2"
                "Kitchen" -> "3"
                else -> "0"
            }
        }

        return TemperatureResponse(
            value = value,
            unit = "°C",
            timestamp = ZonedDateTime.now(),
            location = resolvedLocation ?: "",
            status = "active",
            sensorId = resolvedSensorId ?: "",
            sensorType = "temperature",
            description = "Temperature sensor in $resolvedLocation"
        )
    }
}
