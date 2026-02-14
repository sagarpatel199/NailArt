package com.nailstudio.api.service;

import com.nailstudio.api.dto.SlotDto;
import com.nailstudio.api.entity.AvailabilitySlot;
import com.nailstudio.api.enums.SlotStatus;
import com.nailstudio.api.repository.AvailabilitySlotRepo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class AvailabilityService {

    private final AvailabilitySlotRepo slotRepo;
    private final ZoneId salonZone;
    private static final DateTimeFormatter ISO_OFFSET =
            DateTimeFormatter.ISO_OFFSET_DATE_TIME;

    public AvailabilityService(
            AvailabilitySlotRepo slotRepo,
            @Value("${studio.timezone:UTC}") String salonTimezone
    ) {
        this.slotRepo = slotRepo;
        this.salonZone = ZoneId.of(salonTimezone);
    }

    @Transactional(readOnly = true)
    public List<SlotDto> findOpenSlots(Instant from, Instant to, Long serviceId) {
        List<AvailabilitySlot> slots =
                slotRepo.findByStartUtcBetweenAndStatus(from, to, SlotStatus.OPEN);

        return slots.stream()
                .map(this::toDto)
                .toList();
    }

    private SlotDto toDto(AvailabilitySlot slot) {
        Instant startUtc = slot.getStartUtc();
        Instant endUtc = slot.getEndUtc();

        ZonedDateTime startLocal = startUtc.atZone(salonZone);
        ZonedDateTime endLocal = endUtc.atZone(salonZone);

        String startLocalStr = ISO_OFFSET.format(startLocal); // <-- important
        String endLocalStr = ISO_OFFSET.format(endLocal);

        return new SlotDto(
                slot.getId(),
                startLocalStr,
                endLocalStr,
                startUtc.toString(),
                endUtc.toString(),
                slot.getStatus().name()
        );
    }
}
