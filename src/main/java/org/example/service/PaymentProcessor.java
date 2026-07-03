package org.example.service;

import org.example.enums.PaymentStatus;
import org.example.model.Ticket;
import org.example.strategy.PaymentStrategy;

public class PaymentProcessor {
    private final PaymentStrategy paymentStrategy;


    public PaymentProcessor(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public boolean pay(Ticket ticket , double amount){
        boolean success = paymentStrategy.processPayment(ticket,amount);
        if(success){
            ticket.setPaymentStatus(PaymentStatus.SUCCESS);
        }
        else{
            ticket.setPaymentStatus(PaymentStatus.FAILURE);
            System.out.println("Payment failed for Ticket ID "+ticket.getTicketId());
        }
        return success;
    }
}
