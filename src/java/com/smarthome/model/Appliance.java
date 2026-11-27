package com.smarthome.model;

import java.sql.Timestamp;

public class Appliance {
    private int applianceId;
    private String name;
    private String type;
    private String room;
    private String status;
    private double powerRatingWatts;
    private int addedBy;
    private Timestamp createdAt;

    public Appliance() {}

    public Appliance(int applianceId, String name, String type, String room,
                      String status, double powerRatingWatts, int addedBy, Timestamp createdAt) {
        this.applianceId = applianceId;
        this.name = name;
        this.type = type;
        this.room = room;
        this.status = status;
        this.powerRatingWatts = powerRatingWatts;
        this.addedBy = addedBy;
        this.createdAt = createdAt;
    }

    public int getApplianceId() { return applianceId; }
    public void setApplianceId(int applianceId) { this.applianceId = applianceId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getPowerRatingWatts() { return powerRatingWatts; }
    public void setPowerRatingWatts(double powerRatingWatts) { this.powerRatingWatts = powerRatingWatts; }
    public int getAddedBy() { return addedBy; }
    public void setAddedBy(int addedBy) { this.addedBy = addedBy; }
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
