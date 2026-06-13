package com.parking.controller;

import com.parking.dto.*;
import com.parking.entity.ParkingSpot;
import com.parking.entity.ParkingTicket;
import com.parking.entity.Vehicle;
import com.parking.repository.ParkingSpotRepository;
import com.parking.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VehicleController {

    private final ParkingService parkingService;
    private final ParkingSpotRepository parkingSpotRepository;

    @PostMapping("/entry")
    public ResponseEntity<ParkingTicketDTO> vehicleEntry(@RequestBody VehicleEntryDTO entryDTO) {
        ParkingTicketDTO ticketDTO = parkingService.registerVehicleEntry(entryDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(ticketDTO);
    }

    @PostMapping("/exit/{ticketId}")
    public ResponseEntity<VehicleExitDTO> vehicleExit(@PathVariable Long ticketId) {
        VehicleExitDTO exitDTO = parkingService.processVehicleExit(ticketId);
        return ResponseEntity.ok(exitDTO);
    }

    @GetMapping("/search/{vehicleNumber}")
    public ResponseEntity<?> searchVehicle(@PathVariable String vehicleNumber) {
        ParkingTicket ticket = parkingService.searchByVehicleNumber(vehicleNumber);
        return ResponseEntity.ok(ticket);
    }

    @GetMapping("/availability")
    public ResponseEntity<List<VehicleAvailabilityDTO>> getVehicleAvailability() {
        List<VehicleAvailabilityDTO> availability = List.of(
                new VehicleAvailabilityDTO("car", parkingSpotRepository.countAvailableSpotsByType(ParkingSpot.ParkingSpotType.CAR)),
                new VehicleAvailabilityDTO("bike", parkingSpotRepository.countAvailableSpotsByType(ParkingSpot.ParkingSpotType.BIKE)),
                new VehicleAvailabilityDTO("truck", parkingSpotRepository.countAvailableSpotsByType(ParkingSpot.ParkingSpotType.TRUCK))
        );
        return ResponseEntity.ok(availability);
    }
}
