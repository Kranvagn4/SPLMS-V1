package com.parking.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
public class ParkingTicketDTO {
    private Long ticketId;
    private Integer floorNumber;
    private Integer spotNumber;
    private String entryTime;

    public Long getTicketId() { return ticketId; }
    public void setTicketId(Long ticketId) { this.ticketId = ticketId; }
    public Integer getFloorNumber() { return floorNumber; }
    public void setFloorNumber(Integer floorNumber) { this.floorNumber = floorNumber; }
    public Integer getSpotNumber() { return spotNumber; }
    public void setSpotNumber(Integer spotNumber) { this.spotNumber = spotNumber; }
    public String getEntryTime() { return entryTime; }
    public void setEntryTime(String entryTime) { this.entryTime = entryTime; }
}
