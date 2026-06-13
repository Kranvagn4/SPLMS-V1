package com.parking.service;

import com.parking.dto.*;
import com.parking.entity.*;
import com.parking.exception.NoSpotAvailableException;
import com.parking.exception.ResourceNotFoundException;
import com.parking.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ParkingService {

    private final VehicleRepository vehicleRepository;
    private final ParkingSpotRepository parkingSpotRepository;
    private final ParkingTicketRepository parkingTicketRepository;
    private final FloorRepository floorRepository;
    private final PriceCalculationService priceCalculationService;

    @Transactional
    public ParkingTicketDTO registerVehicleEntry(VehicleEntryDTO entryDTO) {
        // Get or create vehicle
        Vehicle vehicle = vehicleRepository.findByVehicleNumber(entryDTO.getVehicleNumber())
                .orElseGet(() -> {
                    Vehicle newVehicle = new Vehicle();
                    newVehicle.setVehicleNumber(entryDTO.getVehicleNumber());
                    newVehicle.setVehicleType(Vehicle.VehicleType.valueOf(entryDTO.getVehicleType().toUpperCase()));
                    return vehicleRepository.save(newVehicle);
                });

        // Find available spot
        ParkingSpot.ParkingSpotType spotType = ParkingSpot.ParkingSpotType.valueOf(entryDTO.getVehicleType().toUpperCase());
        List<ParkingSpot> availableSpots = parkingSpotRepository.findAvailableSpots(spotType);

        if (availableSpots.isEmpty()) {
            throw new NoSpotAvailableException("No parking spots available for " + entryDTO.getVehicleType());
        }

        // Allocate first available spot
        ParkingSpot spot = availableSpots.get(0);
        spot.setIsAvailable(false);
        parkingSpotRepository.save(spot);

        // Create parking ticket
        ParkingTicket ticket = new ParkingTicket();
        ticket.setVehicle(vehicle);
        ticket.setParkingSpot(spot);
        ticket.setEntryTime(LocalDateTime.now());
        ticket.setIsActive(true);
        ticket = parkingTicketRepository.save(ticket);

        // Return DTO
        ParkingTicketDTO ticketDTO = new ParkingTicketDTO();
        ticketDTO.setTicketId(ticket.getTicketId());
        ticketDTO.setFloorNumber(spot.getFloor().getFloorNumber());
        ticketDTO.setSpotNumber(spot.getSpotNumber());
        ticketDTO.setEntryTime(ticket.getEntryTime().toString());
        return ticketDTO;
    }

    @Transactional
    public VehicleExitDTO processVehicleExit(Long ticketId) {
        ParkingTicket ticket = parkingTicketRepository.findByTicketIdAndIsActiveTrue(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Parking ticket not found: " + ticketId));

        LocalDateTime exitTime = LocalDateTime.now();
        long duration = ChronoUnit.MINUTES.between(ticket.getEntryTime(), exitTime);
        double fee = priceCalculationService.calculateFee(ticket.getVehicle().getVehicleType(), duration);

        ticket.setExitTime(exitTime);
        ticket.setFee(fee);
        ticket.setIsActive(false);
        parkingTicketRepository.save(ticket);

        // Make spot available
        ParkingSpot spot = ticket.getParkingSpot();
        spot.setIsAvailable(true);
        parkingSpotRepository.save(spot);

        // Create and return exit DTO
        VehicleExitDTO exitDTO = new VehicleExitDTO();
        exitDTO.setVehicleNumber(ticket.getVehicle().getVehicleNumber());
        exitDTO.setEntryTime(ticket.getEntryTime().toString());
        exitDTO.setExitTime(exitTime.toString());
        exitDTO.setDuration(duration + " minutes");
        exitDTO.setFee(fee);
        return exitDTO;
    }

    public ParkingTicket searchByVehicleNumber(String vehicleNumber) {
        return parkingTicketRepository.findActiveTicketByVehicleNumber(vehicleNumber)
                .orElseThrow(() -> new ResourceNotFoundException("No active parking found for vehicle: " + vehicleNumber));
    }

    public ParkingTicket getTicketById(Long ticketId) {
        return parkingTicketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Parking ticket not found: " + ticketId));
    }

    public List<ParkingTicket> getParkingHistory() {
        return parkingTicketRepository.findAllCompletedTickets();
    }

    public List<FloorAvailabilityDTO> getFloorAvailability() {
        return floorRepository.findAll().stream()
                .map(floor -> {
                    Long availableSpots = parkingSpotRepository.countAvailableSpotsByFloor(floor.getFloorId());
                    return new FloorAvailabilityDTO(floor.getFloorId(), floor.getFloorNumber(), availableSpots);
                })
                .collect(Collectors.toList());
    }
}
