package com.parking.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
public class VehicleExitDTO {
    private String vehicleNumber;
    private String entryTime;
    private String exitTime;
    private String duration;
    private Double fee;

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }
    public String getEntryTime() { return entryTime; }
    public void setEntryTime(String entryTime) { this.entryTime = entryTime; }
    public String getExitTime() { return exitTime; }
    public void setExitTime(String exitTime) { this.exitTime = exitTime; }
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    public Double getFee() { return fee; }
    public void setFee(Double fee) { this.fee = fee; }
}
