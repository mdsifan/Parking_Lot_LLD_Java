# Parking Lot LLD (Java)

This project is my implementation of the Parking Lot Low-Level Design problem using Java.

The main aim for this project was to learn , build and implement design patterns.
Also learned how to use atomic variables and explored ways to handle concurrency and ended up with the most optimized use.

## Features

- Park and remove vehicles
- Support for Cars, Bikes and Trucks
- Ticket generation while parking
- Parking fee calculation
- Multiple pricing strategies
- Multiple payment methods
- Factory-based object creation

## Design Patterns Used

### Factory Pattern

Used to create different objects without exposing the creation logic(Basically moving the bulky if-else code to a separate file and creating objects according to type).

Examples:
- VehicleFactory
- PricingStrategyFactory
- PaymentStrategyFactory

### Strategy Pattern

Used wherever the behavior can change at runtime.

Implemented for:
- Pricing Strategy
    - TimeBasedPricing
    - EventBasedPricing
- Payment Strategy
    - CashPayment
    - CardPayment
    - UPIPayment

## Project Structure

src
├── enums
├── factory
├── model
├── service
├── strategy
├── utils
├── Main.java
└── ParkingLot.java

## Technologies

- Java
- Maven
- IntelliJ IDEA

## What I Learned

While building this project, I got hands-on experience with:

- Applying Factory , Strategy , Singleton , Builder patterns
- Designing reusable classes
- Separating responsibilities across different packages
- Keeping the code open for extension without modifying existing implementations

## Future Improvements

Some improvements I plan to make are:

- Add different parking spot types
- Store data in a database
- Expose the functionality through Spring Boot REST APIs
- Add authentication and authorization
