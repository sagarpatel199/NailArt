package com.nailstudio.api.dto;

public record BookingDto(
        Long id,
        Long slotId,
        Long serviceId,
        String status,
        String notes
) {}
