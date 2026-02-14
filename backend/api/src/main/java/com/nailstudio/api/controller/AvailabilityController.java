package com.nailstudio.api.controller;

import com.nailstudio.api.dto.SlotDto;
import com.nailstudio.api.service.AvailabilityService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.*;
import java.time.format.DateTimeParseException;
import java.util.List;

@RestController
@RequestMapping("/availability")
public class AvailabilityController {

    private final AvailabilityService svc;
    private final ZoneId salonZone;

    public AvailabilityController(
            AvailabilityService svc,
            @Value("${studio.timezone:UTC}") String salonTimezone
    ) {
        this.svc = svc;
        this.salonZone = ZoneId.of(salonTimezone);
    }

    @GetMapping
    public List<SlotDto> list(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam(required = false) Long serviceId
    ) {
        Instant fromInstant = parseToInstant(from);
        Instant toInstant   = parseToInstant(to);

        return svc.findOpenSlots(fromInstant, toInstant, serviceId);
    }

    private Instant parseToInstant(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("from/to must not be empty");
        }

        // 1) Try full Instant first (e.g. 2025-11-15T09:00:00Z)
        try {
            return Instant.parse(value);
        } catch (DateTimeParseException ignored) {
        }

        // 2) Fall back to local datetime (from <input type="datetime-local">)
        LocalDateTime ldt = LocalDateTime.parse(value);
        return ldt.atZone(salonZone).toInstant();
    }
}
