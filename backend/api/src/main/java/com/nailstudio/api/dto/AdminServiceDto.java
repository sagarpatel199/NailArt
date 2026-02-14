package com.nailstudio.api.dto;

public record AdminServiceDto(
        Long id,
        String name,
        String description,
        int durationMinutes,
        int priceCents,
        boolean active
) {}
