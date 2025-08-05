package org.example.service

import org.example.controller.TelemetryCreateRequest
import org.example.controller.TelemetryResponse
import org.example.model.entity.Telemetry
import org.example.repository.TelemetryRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class TelemetryService(
    private val telemetryRepository: TelemetryRepository,
) {

    @Transactional
    fun createTelemetry(request: TelemetryCreateRequest): Telemetry {
        return telemetryRepository.save(
            Telemetry(
                deviceId = request.deviceId,
                temperature = request.temperature
            )
        )
    }

    @Transactional(readOnly = true)
    fun loadLatestTelemetry(): List<TelemetryResponse> {
        val telemetry = telemetryRepository.findAll() //TODO: optimize request

        return telemetry.map { TelemetryResponse.fromEntity(it) }
    }
}
