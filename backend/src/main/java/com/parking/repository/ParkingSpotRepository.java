package com.parking.repository;

import com.parking.entity.ParkingSpot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {
    
    @Query("SELECT ps FROM ParkingSpot ps WHERE ps.isAvailable = true AND ps.spotType = :spotType ORDER BY ps.floor.floorNumber ASC")
    List<ParkingSpot> findAvailableSpots(@Param("spotType") ParkingSpot.ParkingSpotType spotType);
    
    @Query("SELECT COUNT(ps) FROM ParkingSpot ps WHERE ps.isAvailable = true AND ps.floor.floorId = :floorId")
    Long countAvailableSpotsByFloor(@Param("floorId") Long floorId);
    
    @Query("SELECT COUNT(ps) FROM ParkingSpot ps WHERE ps.isAvailable = true AND ps.spotType = :spotType")
    Long countAvailableSpotsByType(@Param("spotType") ParkingSpot.ParkingSpotType spotType);
}
