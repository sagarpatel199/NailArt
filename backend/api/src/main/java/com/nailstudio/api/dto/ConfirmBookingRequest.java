package com.nailstudio.api.dto;

public class ConfirmBookingRequest {

    private Long slotId;
    private Long serviceId;
    private String notes;

    public ConfirmBookingRequest() {}

    public Long getSlotId() { return slotId; }
    public void setSlotId(Long slotId) { this.slotId = slotId; }

    public Long getServiceId() { return serviceId; }
    public void setServiceId(Long serviceId) { this.serviceId = serviceId; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
