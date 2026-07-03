package org.example.strategy;

import org.example.model.Ticket;

public class CardPayment implements PaymentStrategy{

    @Override
    public boolean processPayment(Ticket ticket, double amount) {
        System.out.println("Paid amount " + amount + " using Card for ticket " + ticket.getTicketId());
        return true;
    }
}
