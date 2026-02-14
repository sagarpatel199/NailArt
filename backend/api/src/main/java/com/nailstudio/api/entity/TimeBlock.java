package com.nailstudio.api.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "time_blocks")
public class TimeBlock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "start_utc", nullable = false)
    private Instant startUtc;

    @Column(name = "end_utc", nullable = false)
    private Instant endUtc;

    @Column(columnDefinition = "text")
    private String reason;

    // For now we just store the ID, not a relation
//    @Column(name = "created_by")
//    private Long createdBy;

    public TimeBlock() {}

    public Long getId() { return id; }

    public Instant getStartUtc() { return startUtc; }
    public void setStartUtc(Instant startUtc) { this.startUtc = startUtc; }

    public Instant getEndUtc() { return endUtc; }
    public void setEndUtc(Instant endUtc) { this.endUtc = endUtc; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

//    public Long getCreatedBy() { return createdBy; }
//    public void setCreatedBy(Long createdBy) { this.createdBy = createdBy; }
}
