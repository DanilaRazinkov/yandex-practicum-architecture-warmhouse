package org.example.model

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.ZonedDateTime

data class TemperatureResponse(
    val value: Double,
    val unit: String,
    val timestamp: ZonedDateTime,
    val location: String,
    val status: String,
    @JsonProperty("sensor_id")
    val sensorId: String,
    @JsonProperty("sensor_type")
    val sensorType: String,
    val description: String,
)
