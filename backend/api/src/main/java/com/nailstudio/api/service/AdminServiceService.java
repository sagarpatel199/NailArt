package com.nailstudio.api.service;

import com.nailstudio.api.dto.AdminServiceDto;
import com.nailstudio.api.dto.AdminServiceRequest;
import com.nailstudio.api.entity.NailService;
import com.nailstudio.api.repository.NailServiceRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminServiceService {

    private final NailServiceRepo repo;

    public AdminServiceService(NailServiceRepo repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<AdminServiceDto> listAll() {
        return repo.findAll().stream()
                .map(this::toDto)
                .toList();
    }

    @Transactional
    public AdminServiceDto create(AdminServiceRequest req) {
        NailService s = new NailService();
        apply(s, req);
        return toDto(repo.save(s));
    }

    @Transactional
    public AdminServiceDto update(Long id, AdminServiceRequest req) {
        NailService s = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Service not found: " + id));
        apply(s, req);
        return toDto(repo.save(s));
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }

    private void apply(NailService s, AdminServiceRequest req) {
        s.setName(req.getName());
        s.setDescription(req.getDescription());
        s.setDurationMinutes(req.getDurationMinutes());
        s.setPriceCents(req.getPriceCents());
        s.setActive(req.isActive());
    }

    private AdminServiceDto toDto(NailService s) {
        return new AdminServiceDto(
                s.getId(),
                s.getName(),
                s.getDescription(),
                s.getDurationMinutes(),
                s.getPriceCents(),
                s.isActive()
        );
    }
}
