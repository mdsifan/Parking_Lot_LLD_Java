package org.example.model;


import lombok.Builder;
import lombok.Data;
import org.example.enums.PaymentStatus;
import org.example.enums.VehicleType;

import java.time.LocalDateTime;

@Data
@Builder
public class Ticket {

    private String ticketId;
    private LocalDateTime entryTime;
    private VehicleType vehicleType;
    private Vehicle vehicle;
    private String floorId;
    private String spotId;
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;


}
