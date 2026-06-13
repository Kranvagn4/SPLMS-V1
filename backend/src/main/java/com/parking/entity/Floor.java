package com.parking.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "floors")
@NoArgsConstructor
@AllArgsConstructor
public class Floor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long floorId;

    @Column(nullable = false)
    private Integer floorNumber;

    // Getters
    public Long getFloorId() { return floorId; }
    public Integer getFloorNumber() { return floorNumber; }

    // Setters
    public void setFloorId(Long floorId) { this.floorId = floorId; }
    public void setFloorNumber(Integer floorNumber) { this.floorNumber = floorNumber; }
}
