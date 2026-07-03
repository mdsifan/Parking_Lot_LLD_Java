package org.example.factory;

import org.example.strategy.EventBasedPricing;
import org.example.strategy.PricingStrategy;
import org.example.strategy.TimeBasedPricing;

public class PricingStrategyFactory {
    public static PricingStrategy get(String type){
        switch(type){
            case "TIME_BASED": return new TimeBasedPricing();
            case "EVENT_BASED": return new EventBasedPricing();
            default: throw new IllegalArgumentException("Invalid pricing strategy type: " + type);
        }
    }
}
