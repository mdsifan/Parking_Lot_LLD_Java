package org.example.model;

import org.example.ParkingLot;
import org.example.enums.GateType;
import org.example.enums.PaymentType;

import java.time.LocalDateTime;

public class ExitGate extends Gate{
    public ExitGate(String id){
        super(id);
    }


    @Override
    public GateType getGateType() {
        return GateType.EXIT;
    }

    //unpark the vehicle
    public void unparkVehicle(String ticketId, LocalDateTime exitTime, PaymentType paymentType) {
        ParkingLot.getInstance().unparkVehicle(ticketId, exitTime, paymentType);
    }
}
