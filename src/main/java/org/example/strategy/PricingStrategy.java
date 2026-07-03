package org.example.strategy;

import org.example.enums.VehicleType;

import java.time.LocalDateTime;

public interface PricingStrategy {
    double calculatePrice(VehicleType vehicleType, LocalDateTime entryTime, LocalDateTime exitTime);
}
