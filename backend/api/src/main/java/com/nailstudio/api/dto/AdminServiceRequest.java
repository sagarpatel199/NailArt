package com.nailstudio.api.dto;

public class AdminServiceRequest {

    private String name;
    private String description;
    private int durationMinutes;
    private int priceCents;
    private boolean active = true;

    public AdminServiceRequest() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }

    public int getPriceCents() { return priceCents; }
    public void setPriceCents(int priceCents) { this.priceCents = priceCents; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
