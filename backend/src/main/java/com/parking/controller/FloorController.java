package com.parking.controller;

import com.parking.dto.FloorAvailabilityDTO;
import com.parking.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/floors")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FloorController {

    private final ParkingService parkingService;

    @GetMapping("/availability")
    public ResponseEntity<List<FloorAvailabilityDTO>> getFloorAvailability() {
        List<FloorAvailabilityDTO> availability = parkingService.getFloorAvailability();
        return ResponseEntity.ok(availability);
    }
}
