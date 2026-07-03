package org.example.model;

import lombok.Getter;
import org.example.enums.VehicleType;

import java.util.HashMap;
import java.util.Map;

@Getter
public class ParkingFloor {
    private final String id;
    private final Map<String, ParkingSpot> parkingSpots = new HashMap<>();

    public ParkingFloor(String id) {
        this.id = id;
    }

    public void addParkingSpot(ParkingSpot parkingSpot) {
        parkingSpots.put(parkingSpot.getId(), parkingSpot);
    }

    public ParkingSpot findAvailableSpot(VehicleType vehicleType) {
        for (ParkingSpot spot : parkingSpots.values()) {
            if (spot.getAllowedVehicleType() == vehicleType && spot.tryOccupy()) {
                return spot;
            }
        }
        return null;
    }


}
