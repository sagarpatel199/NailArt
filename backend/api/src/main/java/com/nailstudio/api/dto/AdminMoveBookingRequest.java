package com.nailstudio.api.dto;

public class AdminMoveBookingRequest {

    private Long newSlotId;

    public AdminMoveBookingRequest() {}

    public Long getNewSlotId() { return newSlotId; }
    public void setNewSlotId(Long newSlotId) { this.newSlotId = newSlotId; }
}
