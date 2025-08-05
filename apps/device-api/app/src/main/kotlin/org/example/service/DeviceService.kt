package org.example.service

import org.example.controller.DeviceCreateRequest
import org.example.controller.DeviceUpdateRequest
import org.example.model.entity.Device
import org.example.repository.DeviceRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
class DeviceService(
    private val deviceRepository: DeviceRepository,
) {

    @Transactional
    fun createDevice(request: DeviceCreateRequest): Device {

        return deviceRepository.save(
            Device(
                typeId = request.typeId,
                houseId = request.houseId,
                serialNumber = request.serialNumber,
                status = Device.DeviceStatus.ACTIVE,
                location = request.location
            )
        )
    }

    @Transactional(readOnly = true)
    fun loadDevice(id: UUID): Device {
        return deviceRepository.findById(id)
            .orElseThrow { NoSuchElementException("Device not found") }
    }

    @Transactional(readOnly = true)
    fun loadDevices(): List<Device> {
        return deviceRepository.findAll().toList()
    }

    @Transactional
    fun updateDevice(id: UUID, request: DeviceUpdateRequest): Device {
        val device = deviceRepository.findById(id)
            .orElseThrow { NoSuchElementException("Device not found") }

        return deviceRepository.save(
            device.copy(
                typeId = request.typeId ?: device.typeId,
                houseId = request.houseId ?: device.houseId,
                serialNumber = request.serialNumber ?: device.serialNumber,
                status = request.status ?: device.status,
                location = request.location ?: device.location,
            )
        )
    }

    @Transactional
    fun deleteDevice(id: UUID) {
        deviceRepository.deleteById(id)
    }

}
