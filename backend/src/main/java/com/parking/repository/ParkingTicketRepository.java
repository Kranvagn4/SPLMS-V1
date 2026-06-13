package com.parking.repository;

import com.parking.entity.ParkingTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {
    
    Optional<ParkingTicket> findByTicketIdAndIsActiveTrue(Long ticketId);
    
    @Query("SELECT pt FROM ParkingTicket pt WHERE pt.vehicle.vehicleNumber = :vehicleNumber AND pt.isActive = true")
    Optional<ParkingTicket> findActiveTicketByVehicleNumber(@Param("vehicleNumber") String vehicleNumber);
    
    @Query("SELECT pt FROM ParkingTicket pt WHERE pt.isActive = false ORDER BY pt.exitTime DESC")
    List<ParkingTicket> findAllCompletedTickets();
}
