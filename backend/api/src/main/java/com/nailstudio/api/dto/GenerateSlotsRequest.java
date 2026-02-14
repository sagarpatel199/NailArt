package com.nailstudio.api.dto;

public class GenerateSlotsRequest {

    private String from;       // local datetime: 2025-01-01T09:00
    private String to;         // local datetime
    private int slotMinutes;

    public GenerateSlotsRequest() {}

    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }

    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }

    public int getSlotMinutes() { return slotMinutes; }
    public void setSlotMinutes(int slotMinutes) { this.slotMinutes = slotMinutes; }
}
