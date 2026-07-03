package org.example.model;

import org.example.ParkingLot;
import org.example.enums.GateType;

import java.time.LocalDateTime;


public class EntryGate extends Gate{

    public EntryGate(String id){
        super(id);
    }

    @Override
    public GateType getGateType() {
        return GateType.ENTRY;
    }

    //park the vehicle
    public Ticket parkVehicle(Vehicle vehicle, LocalDateTime entryTime){
        return ParkingLot.getInstance().parkVehicle(vehicle, entryTime);
    }
}
