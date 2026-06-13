package com.parking.controller;

import com.parking.entity.ParkingTicket;
import com.parking.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ParkingTicketController {

    private final ParkingService parkingService;

    @GetMapping("/{ticketId}")
    public ResponseEntity<ParkingTicket> getTicket(@PathVariable Long ticketId) {
        ParkingTicket ticket = parkingService.getTicketById(ticketId);
        return ResponseEntity.ok(ticket);
    }

    @GetMapping("/history")
    public ResponseEntity<List<ParkingTicket>> getParkingHistory() {
        List<ParkingTicket> history = parkingService.getParkingHistory();
        return ResponseEntity.ok(history);
    }
}
