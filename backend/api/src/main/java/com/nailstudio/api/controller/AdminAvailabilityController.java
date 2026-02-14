package com.nailstudio.api.controller;

import com.nailstudio.api.dto.BlockTimeRequest;
import com.nailstudio.api.dto.GenerateSlotsRequest;
import com.nailstudio.api.service.AdminAvailabilityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminAvailabilityController {

    private final AdminAvailabilityService svc;

    public AdminAvailabilityController(AdminAvailabilityService svc) {
        this.svc = svc;
    }

    @PostMapping("/availability/generate")
    public ResponseEntity<Void> generate(@RequestBody GenerateSlotsRequest req) {
        svc.generateSlots(req);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/blocks")
    public ResponseEntity<Void> block(@RequestBody BlockTimeRequest req) {
        svc.blockTime(req);
        return ResponseEntity.ok().build();
    }
}
