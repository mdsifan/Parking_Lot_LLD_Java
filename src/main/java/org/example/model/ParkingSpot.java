package org.example.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.example.enums.VehicleType;

import java.util.concurrent.atomic.AtomicBoolean;

@Getter
@Setter
@RequiredArgsConstructor
public class ParkingSpot {

    private final String id;
    private final VehicleType allowedVehicleType;

    private AtomicBoolean occupied = new AtomicBoolean(false);

    public boolean isOccupied(){
        return occupied.get();
    }

    public void vacate(){
        occupied.set(false);
    }

    public boolean tryOccupy(){
        return occupied.compareAndSet(false,true);
    }

}
