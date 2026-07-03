package org.example.factory;

import org.example.enums.VehicleType;
import org.example.model.Bike;
import org.example.model.Car;
import org.example.model.Truck;
import org.example.model.Vehicle;

public class VehicleFactory {


    public static Vehicle createVehicle(String number ,VehicleType vehicleType){
        switch(vehicleType)
        {
            case BIKE:
                return new Bike(number);
            case CAR:
                return new Car(number);
            case TRUCK:
                return new Truck(number);
            default:
                throw new IllegalArgumentException("Invalid vehicle type: " + vehicleType);

        }
    }

}