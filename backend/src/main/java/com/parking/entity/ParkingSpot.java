package com.parking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parking_spots")
@NoArgsConstructor
@AllArgsConstructor
public class ParkingSpot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long spotId;

    @ManyToOne
    @JoinColumn(name = "floor_id", nullable = false)
    private Floor floor;

    @Column(nullable = false)
    private Integer spotNumber;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ParkingSpotType spotType;

    @Column(nullable = false)
    private Boolean isAvailable = true;

    public enum ParkingSpotType {
        CAR, BIKE, TRUCK
    }

    // Getters
    public Long getSpotId() { return spotId; }
    public Floor getFloor() { return floor; }
    public Integer getSpotNumber() { return spotNumber; }
    public ParkingSpotType getSpotType() { return spotType; }
    public Boolean getIsAvailable() { return isAvailable; }

    // Setters
    public void setSpotId(Long spotId) { this.spotId = spotId; }
    public void setFloor(Floor floor) { this.floor = floor; }
    public void setSpotNumber(Integer spotNumber) { this.spotNumber = spotNumber; }
    public void setSpotType(ParkingSpotType spotType) { this.spotType = spotType; }
    public void setIsAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; }
}
