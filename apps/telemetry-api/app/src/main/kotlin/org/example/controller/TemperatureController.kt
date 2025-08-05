package org.example.controller

import org.example.model.entity.Telemetry
import org.example.service.TelemetryService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.time.Instant
import java.util.*

data class TelemetryCreateRequest(
    val deviceId: String,
    val temperature: Double,
)

data class TelemetryResponse(
    val id: UUID,
    val deviceId: String,
    val temperature: Double,
    val timestamp: Instant,
) {

    companion object {

        fun fromEntity(telemetry: Telemetry): TelemetryResponse {
            return TelemetryResponse(
                id = telemetry.id!!,
                deviceId = telemetry.deviceId,
                temperature = telemetry.temperature,
                timestamp = telemetry.timestamp
            )
        }
    }
}

@RestController
@RequestMapping("/api/telemetry")
class TelemetryController(
    private val telemetryService: TelemetryService,
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createTelemetry(@RequestBody request: TelemetryCreateRequest): TelemetryResponse {
        return TelemetryResponse.fromEntity(
            telemetryService.createTelemetry(request)
        )
    }

    @GetMapping("/{deviceId}")
    fun loadTelemetry(
    ): List<TelemetryResponse> {
        return telemetryService.loadLatestTelemetry()
    }
}
