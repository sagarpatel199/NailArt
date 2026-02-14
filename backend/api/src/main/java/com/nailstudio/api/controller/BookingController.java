package com.nailstudio.api.controller;

import com.nailstudio.api.dto.BookingDto;
import com.nailstudio.api.dto.ConfirmBookingRequest;
import com.nailstudio.api.dto.HoldSlotRequest;
import com.nailstudio.api.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService svc;

    public BookingController(BookingService svc) {
        this.svc = svc;
    }

    @PostMapping("/hold")
    public ResponseEntity<Void> hold(@RequestBody HoldSlotRequest req) {
        svc.holdSlot(req.getSlotId());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/confirm")
    public ResponseEntity<BookingDto> confirm(@RequestBody ConfirmBookingRequest req) {
        BookingDto dto = svc.confirmBooking(req);
        return ResponseEntity.ok(dto);
    }
}
