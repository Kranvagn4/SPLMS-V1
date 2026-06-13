package com.parking.service;

import com.parking.dto.FloorAvailabilityDTO;
import com.parking.entity.ParkingSpot;
import com.parking.entity.ParkingTicket;
import com.parking.entity.Vehicle;
import com.parking.repository.FloorRepository;
import com.parking.repository.ParkingSpotRepository;
import com.parking.repository.ParkingTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final ParkingTicketRepository ticketRepository;
    private final ParkingSpotRepository spotRepository;
    private final FloorRepository floorRepository;

    public Map<String, Object> getAnalytics() {
        List<ParkingTicket> allTickets = ticketRepository.findAll();
        LocalDate today = LocalDate.now();

        Map<String, Object> analytics = new HashMap<>();

        // Total vehicles parked today
        long totalVehiclesToday = allTickets.stream()
                .filter(t -> t.getEntryTime().toLocalDate().equals(today))
                .count();
        analytics.put("totalVehiclesToday", totalVehiclesToday);

        // Daily revenue
        double dailyRevenue = allTickets.stream()
                .filter(t -> t.getExitTime() != null && t.getExitTime().toLocalDate().equals(today))
                .mapToDouble(t -> t.getFee() != null ? t.getFee() : 0)
                .sum();
        analytics.put("dailyRevenue", dailyRevenue);

        // Weekly revenue (last 7 days)
        LocalDate weekStart = today.minusDays(7);
        double weeklyRevenue = allTickets.stream()
                .filter(t -> t.getExitTime() != null && !t.getExitTime().toLocalDate().isBefore(weekStart))
                .mapToDouble(t -> t.getFee() != null ? t.getFee() : 0)
                .sum();
        analytics.put("weeklyRevenue", weeklyRevenue);

        // Monthly revenue
        YearMonth currentMonth = YearMonth.now();
        double monthlyRevenue = allTickets.stream()
                .filter(t -> t.getExitTime() != null && YearMonth.from(t.getExitTime()).equals(currentMonth))
                .mapToDouble(t -> t.getFee() != null ? t.getFee() : 0)
                .sum();
        analytics.put("monthlyRevenue", monthlyRevenue);

        // Total revenue
        double totalRevenue = allTickets.stream()
                .filter(t -> t.getFee() != null)
                .mapToDouble(ParkingTicket::getFee)
                .sum();
        analytics.put("totalRevenue", totalRevenue);

        // Most used floor
        Long mostUsedFloor = allTickets.stream()
                .collect(Collectors.groupingBy(t -> t.getParkingSpot().getFloor().getFloorNumber(), Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(e -> (long) e.getKey())
                .orElse(0L);
        analytics.put("mostUsedFloor", mostUsedFloor);

        // Most used vehicle type
        String mostUsedVehicleType = allTickets.stream()
                .collect(Collectors.groupingBy(t -> t.getVehicle().getVehicleType().toString(), Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(e -> e.getKey().toLowerCase())
                .orElse("N/A");
        analytics.put("mostUsedVehicleType", mostUsedVehicleType);

        // Occupancy percentage
        long totalSpots = spotRepository.count();
        long occupiedSpots = allTickets.stream()
                .filter(t -> t.isActive)
                .count();
        double occupancyPercentage = totalSpots > 0 ? (occupiedSpots * 100.0) / totalSpots : 0;
        analytics.put("occupancyPercentage", Math.round(occupancyPercentage));

        return analytics;
    }
}
