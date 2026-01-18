# RideWise 🚖

[cite_start]**RideWise** is a simplified, console-based ride-sharing system (similar to Uber/Ola) designed to demonstrate high-quality Low-Level Design (LLD) and Object-Oriented Programming principles[cite: 2].

[cite_start]This project focuses on **Composition over Inheritance** and the **Strategy Pattern** to create a system that is loosely coupled and easily extensible[cite: 8, 9].

---

## 📚 Learning Objectives & Design Principles

[cite_start]The primary goal of this codebase is to showcase the practical application of **SOLID Principles**[cite: 10]:

* **Single Responsibility Principle (SRP):** Distinct services handle specific logic (e.g., `RiderService` manages riders, `RideService` manages trip lifecycles).
* **Open/Closed Principle (OCP):** New pricing or driver matching logic can be added by creating new Strategy classes without modifying existing Service code.
* [cite_start]**Dependency Inversion Principle (DIP):** High-level modules (`RideService`) depend on abstractions (`FareStrategy` interface), not concrete implementations[cite: 22, 24].
* [cite_start]**Strategy Pattern:** Algorithms for *matching drivers* and *calculating fares* are encapsulated in separate classes and injected at runtime[cite: 9].

---

## 🚀 Features

* **User Management:** Register Riders and Drivers with location coordinates.
* [cite_start]**Driver Availability:** Track driver status and availability[cite: 18].
* [cite_start]**Ride Booking:** Match a rider to a driver based on a specific strategy (e.g., "Nearest Driver")[cite: 38].
* [cite_start]**Dynamic Pricing:** Calculate fares based on distance and strategy[cite: 41].
* [cite_start]**Lifecycle Tracking:** Manage ride status (`REQUESTED` -> `ASSIGNED` -> `COMPLETED`)[cite: 6].

---

## 📂 Project Structure

[cite_start]The project follows a standard Java package structure separating models, services, and strategies [cite: 25-51].

```text
src/com/airtribe/ridewise/
├── Main.java                   // Entry point & Console Menu
├── model/                      // Domain Entities
│   ├── Rider.java
│   ├── Driver.java
│   ├── Ride.java
│   └── RideStatus.java
├── service/                    // Business Logic Layer
│   ├── RiderService.java
│   ├── DriverService.java
│   └── RideService.java
├── strategy/                   // Strategy Pattern Implementations
│   ├── RideMatchingStrategy.java  // Interface
│   ├── NearestDriverStrategy.java // Implementation
│   ├── FareStrategy.java          // Interface
│   └── DefaultFareStrategy.java   // Implementation
└── exception/                  // Custom Exceptions
    └── NoDriverAvailableException.java


Setup & Execution
Prerequisites
Java Development Kit (JDK) 8 or higher.

A terminal or command prompt.

Step 1: Compile
Navigate to the root project directory and compile the source code.

javac -d bin src/com/airtribe/ridewise/**/*.java




Step 2: Run
Execute the compiled classes.

java -cp bin com.airtribe.ridewise.Main


Usage Guide
Once the application is running, follow the console prompts:

Register Rider: Enter ID, Name, and Coordinates (e.g., 0, 0).

Register Driver: Enter ID, Name, and Coordinates (e.g., 5, 5).

Request Ride: Enter the Rider ID. The system will use the NearestDriverStrategy to find the closest available driver.

Complete Ride: Enter the Ride ID generated in the previous step. The system will calculate the final fare using the DefaultFareStrategy.
