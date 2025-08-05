package org.example.model.entity

import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Column
import org.springframework.data.relational.core.mapping.Table
import java.util.*

@Table("device")
data class Device(
    @Id
    val id: UUID? = null,

    @Column("type_id")
    val typeId: Int,

    @Column("house_id")
    val houseId: UUID,

    @Column("serial_number")
    val serialNumber: UUID,

    val status: DeviceStatus,
    val location: String,
) {

    enum class DeviceStatus {
        ACTIVE,
        INACTIVE
    }
}
