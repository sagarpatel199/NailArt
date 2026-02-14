package com.nailstudio.api.dto;

public record AdminBookingDto(
        Long id,
        String serviceName,
        String status,
        String slotStartLocal,
        String slotEndLocal,
        String notes
) {}
