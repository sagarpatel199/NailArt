package com.nailstudio.api.controller;

import com.nailstudio.api.dto.AdminBookingDto;
import com.nailstudio.api.dto.AdminCancelBookingRequest;
import com.nailstudio.api.dto.AdminMoveBookingRequest;
import com.nailstudio.api.service.AdminBookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/bookings")
public class AdminBookingController {

    private final AdminBookingService svc;

    public AdminBookingController(AdminBookingService svc) {
        this.svc = svc;
    }

    @GetMapping
    public List<AdminBookingDto> list() {
        return svc.listAll();
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Void> cancel(
            @PathVariable Long id,
            @RequestBody(required = false) AdminCancelBookingRequest req
    ) {
        String reason = req != null ? req.getReason() : null;
        svc.cancelBooking(id, reason);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/move")
    public ResponseEntity<Void> move(
            @PathVariable Long id,
            @RequestBody AdminMoveBookingRequest req
    ) {
        svc.moveBooking(id, req.getNewSlotId());
        return ResponseEntity.ok().build();
    }
}
