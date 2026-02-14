package com.nailstudio.api.service;

import com.nailstudio.api.dto.BlockTimeRequest;
import com.nailstudio.api.dto.GenerateSlotsRequest;
import com.nailstudio.api.entity.AvailabilitySlot;
import com.nailstudio.api.entity.TimeBlock;
import com.nailstudio.api.enums.SlotStatus;
import com.nailstudio.api.repository.AvailabilitySlotRepo;
import com.nailstudio.api.repository.TimeBlockRepo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.List;

@Service
public class AdminAvailabilityService {

    private final AvailabilitySlotRepo slotRepo;
    private final TimeBlockRepo timeBlockRepo;
    private final ZoneId salonZone;

    public AdminAvailabilityService(
            AvailabilitySlotRepo slotRepo,
            TimeBlockRepo timeBlockRepo,
            @Value("${studio.timezone:UTC}") String salonTimezone
    ) {
        this.slotRepo = slotRepo;
        this.timeBlockRepo = timeBlockRepo;
        this.salonZone = ZoneId.of(salonTimezone);
    }

    @Transactional
    public void generateSlots(GenerateSlotsRequest req) {
        LocalDateTime fromLocal = LocalDateTime.parse(req.getFrom()); // e.g. 2025-01-01T09:00
        LocalDateTime toLocal = LocalDateTime.parse(req.getTo());

        ZonedDateTime fromZoned = fromLocal.atZone(salonZone);
        ZonedDateTime toZoned = toLocal.atZone(salonZone);

        int minutes = req.getSlotMinutes();
        if (minutes <= 0) {
            throw new IllegalArgumentException("slotMinutes must be > 0");
        }

        ZonedDateTime cursor = fromZoned;
        while (cursor.plusMinutes(minutes).isBefore(toZoned) || cursor.plusMinutes(minutes).isEqual(toZoned)) {
            Instant startUtc = cursor.toInstant();
            Instant endUtc = cursor.plusMinutes(minutes).toInstant();

            boolean exists = slotRepo.existsByStartUtcAndEndUtc(startUtc, endUtc);
            if (!exists) {
                AvailabilitySlot slot = new AvailabilitySlot();
                slot.setStartUtc(startUtc);
                slot.setEndUtc(endUtc);
                slot.setStatus(SlotStatus.OPEN);
                slotRepo.save(slot);
            }

            cursor = cursor.plusMinutes(minutes);
        }
    }

    @Transactional
    public void blockTime(BlockTimeRequest req) {
        LocalDateTime startLocal = LocalDateTime.parse(req.getStart());
        LocalDateTime endLocal = LocalDateTime.parse(req.getEnd());
        ZonedDateTime startZoned = startLocal.atZone(salonZone);
        ZonedDateTime endZoned = endLocal.atZone(salonZone);

        Instant startUtc = startZoned.toInstant();
        Instant endUtc = endZoned.toInstant();

        TimeBlock block = new TimeBlock();
        block.setStartUtc(startUtc);
        block.setEndUtc(endUtc);
        block.setReason(req.getReason());
//        block.setCreatedBy(null); // later: admin user id
        timeBlockRepo.save(block);

        // Mark overlapping OPEN slots as BLOCKED
        List<AvailabilitySlot> overlapping = slotRepo
                .findByStartUtcLessThanAndEndUtcGreaterThanAndStatus(
                        endUtc, startUtc, SlotStatus.OPEN);

        for (AvailabilitySlot slot : overlapping) {
            slot.setStatus(SlotStatus.BLOCKED);
            slotRepo.save(slot);
        }
    }
}
