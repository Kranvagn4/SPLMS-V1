package com.parking.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
public class VehicleEntryDTO {
    private String vehicleNumber;
    private String vehicleType;

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }
    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
}
