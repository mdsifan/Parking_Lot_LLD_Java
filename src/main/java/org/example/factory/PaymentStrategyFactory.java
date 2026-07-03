package org.example.factory;

import org.example.strategy.CardPayment;
import org.example.strategy.CashPayment;
import org.example.strategy.PaymentStrategy;
import org.example.strategy.UPIPayment;

public class PaymentStrategyFactory {

    public static PaymentStrategy get(String paymentType){
        switch (paymentType.toUpperCase()){
            case "CASH": return new CashPayment();

            case "UPI":return new UPIPayment();

            case"CARD":return new CardPayment();

            default: throw new IllegalArgumentException("Invalid payment type: " + paymentType);
        }
    }

}
