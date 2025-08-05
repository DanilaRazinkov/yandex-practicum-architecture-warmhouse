package org.example.repository

import org.example.model.entity.Telemetry
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface TelemetryRepository : CrudRepository<Telemetry, UUID>
