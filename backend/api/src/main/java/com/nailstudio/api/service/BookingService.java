package com.nailstudio.api.service;

import com.nailstudio.api.dto.HoldSlotRequest;
import com.nailstudio.api.entity.AvailabilitySlot;
import com.nailstudio.api.entity.Booking;
import com.nailstudio.api.enums.SlotStatus;
import com.nailstudio.api.repository.AvailabilitySlotRepo;
import com.nailstudio.api.repository.BookingRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.Instant;

@Service
public class BookingService {

    private final AvailabilitySlotRepo slotRepo;
    private final BookingRepo bookingRepo;

    public BookingService(AvailabilitySlotRepo slotRepo, BookingRepo bookingRepo) {
        this.slotRepo = slotRepo;
        this.bookingRepo = bookingRepo;
    }

    @Transactional
    public /* whatever you used before, e.g. HoldSlotResponse */ Object holdSlot(HoldSlotRequest req) {
        // 1) Load slot
        AvailabilitySlot slot = slotRepo.findById(req.getSlotId())
                .orElseThrow(() -> new IllegalArgumentException("Slot not found: " + req.getSlotId()));

        Instant now = Instant.now();

        // 2) Auto-release expired HELD slots
        if (slot.getStatus() == SlotStatus.HELD
                && slot.getHoldExpiresAt() != null
                && slot.getHoldExpiresAt().isBefore(now)) {

            slot.setStatus(SlotStatus.OPEN);
            slot.setHoldExpiresAt(null);
        }

        // 3) Now enforce OPEN
        if (slot.getStatus() != SlotStatus.OPEN) {
            // This is where your "Slot not open" was coming from
            throw new IllegalStateException("Slot not open; current status = " + slot.getStatus());
        }

        // 4) Mark as HELD for some time (e.g. 15 min)
        slot.setStatus(SlotStatus.HELD);
        slot.setHoldExpiresAt(now.plus(Duration.ofMinutes(15)));
        slotRepo.save(slot);

        // 5) If your HoldSlotRequest has customer/service info, persist a Booking
        Booking booking = new Booking();
        booking.setSlot(slot);

        // only set these if they actually exist on your HoldSlotRequest
        booking.setServiceId(req.getServiceId());
        booking.setCustomerName(req.getCustomerName());
        booking.setCustomerPhone(req.getCustomerPhone());

        booking.setStatus("REQUESTED"); // or whatever you decided
        bookingRepo.save(booking);

        // 6) Return whatever your controller expects
        // if you have a HoldSlotResponse DTO, fill it here instead of Object
        return booking; // or new HoldSlotResponse(booking.getId(), slot.getId());
    }
}
