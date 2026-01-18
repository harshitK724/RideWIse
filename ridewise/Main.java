package com.airtribe.ridewise;

import com.airtribe.ridewise.model.*;
import com.airtribe.ridewise.service.*;
import com.airtribe.ridewise.strategy.*;
import com.airtribe.ridewise.exception.NoDriverAvailableException;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Initialize Services
        RiderService riderService = new RiderService();
        DriverService driverService = new DriverService();

        // Inject Default Strategies (can be swapped easily)
        RideService rideService = new RideService(
            new NearestDriverStrategy(),
            new DefaultFareStrategy()
        );

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=== Welcome to RideWise ===");

        while (running) {
            System.out.println("\n1. Register Rider");
            System.out.println("2. Register Driver");
            System.out.println("3. Request Ride");
            System.out.println("4. Complete Ride");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Rider ID: ");
                        String rId = scanner.nextLine();
                        System.out.print("Enter Name: ");
                        String rName = scanner.nextLine();
                        System.out.print("Enter X Coordinate: ");
                        int rX = scanner.nextInt();
                        System.out.print("Enter Y Coordinate: ");
                        int rY = scanner.nextInt();
                        riderService.registerRider(rId, rName, rX, rY);
                        System.out.println("Rider registered successfully.");
                        break;

                    case 2:
                        System.out.print("Enter Driver ID: ");
                        String dId = scanner.nextLine();
                        System.out.print("Enter Name: ");
                        String dName = scanner.nextLine();
                        System.out.print("Enter X Coordinate: ");
                        int dX = scanner.nextInt();
                        System.out.print("Enter Y Coordinate: ");
                        int dY = scanner.nextInt();
                        driverService.registerDriver(dId, dName, dX, dY);
                        System.out.println("Driver registered successfully.");
                        break;

                    case 3:
                        System.out.print("Enter Rider ID: ");
                        String riderId = scanner.nextLine();
                        Rider rider = riderService.getRider(riderId);
                        if (rider == null) {
                            System.out.println("Rider not found.");
                            break;
                        }
                        
                        Ride ride = rideService.requestRide(
                            rider, 
                            driverService.getAvailableDrivers()
                        );
                        System.out.println("Ride Started! ID: " + ride.getId());
                        break;

                    case 4:
                        System.out.print("Enter Ride ID to complete: ");
                        String rideId = scanner.nextLine();
                        rideService.completeRide(rideId);
                        break;

                    case 5:
                        running = false;
                        System.out.println("Exiting RideWise. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            } catch (NoDriverAvailableException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
        scanner.close();
    }
}