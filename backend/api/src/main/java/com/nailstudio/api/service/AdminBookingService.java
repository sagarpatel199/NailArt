package com.nailstudio.api.service;

import com.nailstudio.api.dto.AdminBookingDto;
import com.nailstudio.api.entity.AvailabilitySlot;
import com.nailstudio.api.entity.Booking;
import com.nailstudio.api.enums.BookingStatus;
import com.nailstudio.api.enums.SlotStatus;
import com.nailstudio.api.repository.AvailabilitySlotRepo;
import com.nailstudio.api.repository.BookingRepo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class AdminBookingService {

    private final BookingRepo bookingRepo;
    private final AvailabilitySlotRepo slotRepo;   // <--- add
    private final ZoneId salonZone;
    private static final DateTimeFormatter ISO_OFFSET =
            DateTimeFormatter.ISO_OFFSET_DATE_TIME;

    public AdminBookingService(
            BookingRepo bookingRepo,
            AvailabilitySlotRepo slotRepo,               // <--- add
            @Value("${studio.timezone:UTC}") String salonTimezone
    ) {
        this.bookingRepo = bookingRepo;
        this.slotRepo = slotRepo;                      // <--- add
        this.salonZone = ZoneId.of(salonTimezone);
    }

    public List<AdminBookingDto> listAll() {
        return bookingRepo.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    // NEW: cancel booking
    @Transactional
    public void cancelBooking(Long id, String reason) {
        Booking booking = bookingRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + id));

        AvailabilitySlot slot = booking.getSlot();
        // free the slot
        slot.setStatus(SlotStatus.OPEN);
        slotRepo.save(slot);

        booking.setStatus(BookingStatus.CANCELLED);
        if (reason != null && !reason.isBlank()) {
            String existing = booking.getNotes();
            booking.setNotes(
                    (existing == null ? "" : existing + " | ") +
                            "Cancelled: " + reason
            );
        }
        bookingRepo.save(booking);
    }

    // NEW: move booking to another open slot
    @Transactional
    public void moveBooking(Long id, Long newSlotId) {
        Booking booking = bookingRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found: " + id));

        AvailabilitySlot oldSlot = booking.getSlot();
        AvailabilitySlot newSlot = slotRepo.findById(newSlotId)
                .orElseThrow(() -> new IllegalArgumentException("Slot not found: " + newSlotId));

        if (newSlot.getStatus() != SlotStatus.OPEN) {
            throw new IllegalStateException("New slot is not OPEN");
        }

        // free old slot
        oldSlot.setStatus(SlotStatus.OPEN);
        slotRepo.save(oldSlot);

        // book new slot
        newSlot.setStatus(SlotStatus.BOOKED);
        slotRepo.save(newSlot);

        booking.setSlot(newSlot);
        booking.setStatus(BookingStatus.RESCHEDULED);   // or CONFIRMED if you prefer
        bookingRepo.save(booking);
    }

    private AdminBookingDto toDto(Booking booking) {
        AvailabilitySlot slot = booking.getSlot();

        ZonedDateTime startLocal = slot.getStartUtc().atZone(salonZone);
        ZonedDateTime endLocal = slot.getEndUtc().atZone(salonZone);

        return new AdminBookingDto(
                booking.getId(),
                booking.getService().getName(),
                booking.getStatus().name(),
                ISO_OFFSET.format(startLocal),
                ISO_OFFSET.format(endLocal),
                booking.getNotes()
        );
    }
}
