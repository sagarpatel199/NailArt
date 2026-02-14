package com.nailstudio.api.dto;

public class AdminCancelBookingRequest {
    private String reason;

    public AdminCancelBookingRequest() {}

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
