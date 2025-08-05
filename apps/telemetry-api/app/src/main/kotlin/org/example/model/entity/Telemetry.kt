package org.example.model.entity

import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table
import java.time.Instant
import java.util.*

@Table("telemetry")
data class Telemetry(
    @Id
    val id: UUID? = null,

    @Column("device_id")
    val deviceId: String,

    val temperature: Double,

    val timestamp: Instant = Instant.now(),
)
