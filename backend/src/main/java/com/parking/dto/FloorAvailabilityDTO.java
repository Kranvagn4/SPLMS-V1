package com.parking.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
public class FloorAvailabilityDTO {
    private Long floorId;
    private Integer floorNumber;
    private Long availableSpots;

    public Long getFloorId() { return floorId; }
    public void setFloorId(Long floorId) { this.floorId = floorId; }
    public Integer getFloorNumber() { return floorNumber; }
    public void setFloorNumber(Integer floorNumber) { this.floorNumber = floorNumber; }
    public Long getAvailableSpots() { return availableSpots; }
    public void setAvailableSpots(Long availableSpots) { this.availableSpots = availableSpots; }
}
