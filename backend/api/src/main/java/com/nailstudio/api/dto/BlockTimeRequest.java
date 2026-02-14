package com.nailstudio.api.dto;

public class BlockTimeRequest {

    private String start;  // local datetime
    private String end;    // local datetime
    private String reason;

    public BlockTimeRequest() {}

    public String getStart() { return start; }
    public void setStart(String start) { this.start = start; }

    public String getEnd() { return end; }
    public void setEnd(String end) { this.end = end; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
