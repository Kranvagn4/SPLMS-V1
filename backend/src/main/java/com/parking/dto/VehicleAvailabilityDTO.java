package com.parking.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
public class VehicleAvailabilityDTO {
    private String vehicleType;
    private Long availableSpots;

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }
    public Long getAvailableSpots() { return availableSpots; }
    public void setAvailableSpots(Long availableSpots) { this.availableSpots = availableSpots; }
}
