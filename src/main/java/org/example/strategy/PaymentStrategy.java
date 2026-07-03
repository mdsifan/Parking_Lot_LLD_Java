package org.example.strategy;

import org.example.enums.PaymentType;
import org.example.model.Ticket;

public interface PaymentStrategy {

    boolean processPayment(Ticket ticket,double amount);

}
