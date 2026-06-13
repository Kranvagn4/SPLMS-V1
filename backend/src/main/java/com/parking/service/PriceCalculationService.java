package com.parking.service;

import com.parking.entity.Vehicle;
import org.springframework.stereotype.Service;

@Service
public class PriceCalculationService {

    private static final double CAR_FIRST_HOUR = 50.0;
    private static final double CAR_ADDITIONAL_HOUR = 20.0;
    private static final double BIKE_FIRST_HOUR = 20.0;
    private static final double BIKE_ADDITIONAL_HOUR = 10.0;
    private static final double TRUCK_FIRST_HOUR = 100.0;
    private static final double TRUCK_ADDITIONAL_HOUR = 50.0;

    public double calculateFee(Vehicle.VehicleType vehicleType, long durationMinutes) {
        long hours = durationMinutes / 60;
        long remainingMinutes = durationMinutes % 60;

        double fee = 0.0;

        switch (vehicleType) {
            case CAR:
                fee = CAR_FIRST_HOUR;
                if (hours > 1) {
                    fee += (hours - 1) * CAR_ADDITIONAL_HOUR;
                }
                if (remainingMinutes > 0) {
                    fee += CAR_ADDITIONAL_HOUR / 60.0 * remainingMinutes;
                }
                break;

            case BIKE:
                fee = BIKE_FIRST_HOUR;
                if (hours > 1) {
                    fee += (hours - 1) * BIKE_ADDITIONAL_HOUR;
                }
                if (remainingMinutes > 0) {
                    fee += BIKE_ADDITIONAL_HOUR / 60.0 * remainingMinutes;
                }
                break;

            case TRUCK:
                fee = TRUCK_FIRST_HOUR;
                if (hours > 1) {
                    fee += (hours - 1) * TRUCK_ADDITIONAL_HOUR;
                }
                if (remainingMinutes > 0) {
                    fee += TRUCK_ADDITIONAL_HOUR / 60.0 * remainingMinutes;
                }
                break;
        }

        return Math.round(fee * 100.0) / 100.0;
    }
}
