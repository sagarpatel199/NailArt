package com.nailstudio.api.controller;

import com.nailstudio.api.dto.AdminServiceDto;
import com.nailstudio.api.dto.AdminServiceRequest;
import com.nailstudio.api.service.AdminServiceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/services")
public class AdminServiceController {

    private final AdminServiceService svc;

    public AdminServiceController(AdminServiceService svc) {
        this.svc = svc;
    }

    @GetMapping
    public List<AdminServiceDto> list() {
        return svc.listAll();
    }

    @PostMapping
    public ResponseEntity<AdminServiceDto> create(@RequestBody AdminServiceRequest req) {
        return ResponseEntity.ok(svc.create(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AdminServiceDto> update(
            @PathVariable Long id,
            @RequestBody AdminServiceRequest req
    ) {
        return ResponseEntity.ok(svc.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        svc.delete(id);
        return ResponseEntity.noContent().build();
    }
}
