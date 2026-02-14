package com.nailstudio.api.repository;

import com.nailstudio.api.entity.AvailabilitySlot;
import com.nailstudio.api.enums.SlotStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

public interface AvailabilitySlotRepo extends JpaRepository<AvailabilitySlot, Long> {

    @Transactional(readOnly = true)
    List<AvailabilitySlot> findByStartUtcBetweenAndStatus(
            Instant from,
            Instant to,
            SlotStatus status
    );

    boolean existsByStartUtcAndEndUtc(Instant startUtc, Instant endUtc);

    List<AvailabilitySlot> findByStartUtcLessThanAndEndUtcGreaterThanAndStatus(
            Instant endExclusive,
            Instant startExclusive,
            SlotStatus status
    );
}
