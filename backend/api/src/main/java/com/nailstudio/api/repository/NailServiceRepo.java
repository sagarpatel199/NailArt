package com.nailstudio.api.repository;

import com.nailstudio.api.entity.NailService;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NailServiceRepo extends JpaRepository<NailService, Long> {
    List<NailService> findByActiveTrue();
}