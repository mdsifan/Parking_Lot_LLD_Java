package org.example.strategy;

import org.example.model.Ticket;

public class CashPayment implements PaymentStrategy{
    @Override
    public boolean processPayment(Ticket ticket, double amount) {
        System.out.println("Payment of amount "+amount+" is done using cash for ticket with id"+ticket.getTicketId());
        return true;
    }
}
