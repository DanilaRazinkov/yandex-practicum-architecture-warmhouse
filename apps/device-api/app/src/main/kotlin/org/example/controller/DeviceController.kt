package org.example.controller

import org.example.model.entity.Device
import org.example.service.DeviceService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.*

data class DeviceResponse(
    val id: UUID,
    val typeId: Int,
    val houseId: UUID,
    val serialNumber: UUID,
    val status: Device.DeviceStatus,
    val location: String,
) {

    companion object {

        fun fromEntity(device: Device): DeviceResponse {
            return DeviceResponse(
                id = device.id!!,
                typeId = device.typeId,
                houseId = device.houseId,
                serialNumber = device.serialNumber,
                status = device.status,
                location = device.location,
            )
        }
    }
}

data class DeviceCreateRequest(
    val typeId: Int,
    val houseId: UUID,
    val serialNumber: UUID,
    val location: String,
)

data class DeviceUpdateRequest(
    val typeId: Int? = null,
    val houseId: UUID? = null,
    val serialNumber: UUID? = null,
    val status: Device.DeviceStatus? = null,
    val location: String? = null,
)

@RestController
@RequestMapping("/api/devices")
class DeviceController(
    private val deviceService: DeviceService,
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createDevice(@RequestBody request: DeviceCreateRequest) =
        DeviceResponse.fromEntity(deviceService.createDevice(request))

    @GetMapping
    fun loadDevices() =
        deviceService.loadDevices().map { DeviceResponse.fromEntity(it) }

    @GetMapping("/{id}")
    fun loadDevice(@PathVariable id: UUID) =
        DeviceResponse.fromEntity(deviceService.loadDevice(id))

    @PutMapping("/{id}")
    fun updateDevice(
        @PathVariable id: UUID,
        @RequestBody request: DeviceUpdateRequest,
    ) = DeviceResponse.fromEntity(deviceService.updateDevice(id, request))

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteDevice(@PathVariable id: UUID) =
        deviceService.deleteDevice(id)
}
