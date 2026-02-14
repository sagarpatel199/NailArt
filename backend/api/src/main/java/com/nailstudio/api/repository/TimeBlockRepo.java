package com.nailstudio.api.repository;

import com.nailstudio.api.entity.TimeBlock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TimeBlockRepo extends JpaRepository<TimeBlock, Long> {
}
