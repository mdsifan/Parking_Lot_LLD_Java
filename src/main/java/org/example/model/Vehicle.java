package org.example.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.example.enums.VehicleType;

@Getter
@RequiredArgsConstructor
public  class Vehicle {
    private final String number;
    private final VehicleType vehicleType;

}
