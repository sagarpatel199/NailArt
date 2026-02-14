package com.nailstudio.api.controller;

import com.nailstudio.api.entity.NailService;
import com.nailstudio.api.repository.NailServiceRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/services")
public class ServiceController {

    private final NailServiceRepo repo;

    public ServiceController(NailServiceRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<NailService> listActive() {
        return repo.findByActiveTrue();
    }
}
