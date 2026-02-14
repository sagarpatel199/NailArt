package com.nailstudio.api.dto;

public record SlotDto(Long id, String startLocal, String endLocal, String startUtc, String endUtc, String status) {
}
