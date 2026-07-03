package org.example;

import org.example.enums.VehicleType;
import org.example.factory.VehicleFactory;
import org.example.model.*;
import org.example.utils.DateTimeParser;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ParkingLot lot = ParkingLot.getInstance();

        EntryGate entryGate = new EntryGate("EN1");
        ExitGate exitGate = new ExitGate("EX1");

        ParkingFloor floor1 = new ParkingFloor("Parking Floor 1");
        floor1.addParkingSpot(new ParkingSpot("F1S1", VehicleType.BIKE));
        floor1.addParkingSpot(new ParkingSpot("F1S2",VehicleType.CAR));
        floor1.addParkingSpot(new ParkingSpot("F1S3", VehicleType.TRUCK));
        floor1.addParkingSpot(new ParkingSpot("F1S4",VehicleType.CAR));
        lot.addFloor(floor1);

        System.out.println("---------------------------------------------------------------");

        Vehicle car = VehicleFactory.createVehicle("KA-01-AB-1234",VehicleType.CAR);
        System.out.println("--------------------------");

        Vehicle bike1 = VehicleFactory.createVehicle("KA01AB1234", VehicleType.BIKE);
        Vehicle bike2 = VehicleFactory.createVehicle("KA01AB5678", VehicleType.BIKE);
        LocalDateTime entryTime = DateTimeParser.parse("29 Jun 7:30 AM 2026");
        System.out.println(entryTime.truncatedTo(ChronoUnit.HOURS));

        Thread t1 = new Thread(() -> entryGate.parkVehicle(bike1, entryTime));
        Thread t2 = new Thread(() -> entryGate.parkVehicle(bike2, entryTime));

        t1.start();
        t2.start();

    }


}