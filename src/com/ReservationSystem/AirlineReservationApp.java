package com.ReservationSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AirlineReservationApp {
    private static List<Flight> flights = new ArrayList<>();
    private static List<Booking> bookings = new ArrayList<>();
    private static int bookingCounter = 1001;
    public static void main(String[] args) {
        seedFlights();
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("=== Airline Reservation System ===");
            System.out.println("1. View Available Flights");
            System.out.println("2. Book a Ticket");
            System.out.println("3. Cancel a Booking");
            System.out.println("4. View All Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            switch (choice) {
                case 1 -> viewFlights();
                case 2 -> bookTicket(scanner);
                case 3 -> cancelBooking(scanner);
                case 4 -> viewBookings();
                case 5 -> System.out.println("Thank you for using the Airline Reservation System!");
                default -> System.out.println("Invalid choice. Try again.\n");
            }
        } while (choice != 5);

        scanner.close();
    }
    private static void seedFlights() {
        flights.add(new Flight("AI101", "Hyderabad", "Delhi", "06:30 AM", 50, 5200.00));
        flights.add(new Flight("AI204", "Hyderabad", "Mumbai", "09:15 AM", 40, 3800.00));
        flights.add(new Flight("6E305", "Delhi", "Bengaluru", "01:45 PM", 60, 6100.00));
        flights.add(new Flight("UK412", "Mumbai", "Kolkata", "05:00 PM", 35, 5500.00));
    }
    private static void viewFlights() {
        System.out.println("\n--- Available Flights ---");
        for (Flight flight : flights) {
            System.out.println(flight);
        }
        System.out.println();
    }
    private static void bookTicket(Scanner scanner) {
        viewFlights();
        System.out.print("Enter Flight Number to book: ");
        String flightNo = scanner.nextLine().trim().toUpperCase();
        Flight selectedFlight = null;
        for (Flight f : flights) {
            if (f.getFlightNumber().equalsIgnoreCase(flightNo)) {
                selectedFlight = f;
                break;
            }
        }
        if (selectedFlight == null) {
            System.out.println("Flight not found.\n");
            return;
        }
        System.out.print("Enter Passenger Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Number of Seats: ");
        int seats = scanner.nextInt();
        scanner.nextLine(); // consume newline
        if (seats <= 0) {
            System.out.println("Number of seats must be at least 1.\n");
            return;
        }
        if (selectedFlight.bookSeat(seats)) {
            String bookingId = "BK" + bookingCounter++;
            Booking booking = new Booking(bookingId, name, selectedFlight, seats);
            bookings.add(booking);
            System.out.println("Booking confirmed!");
            booking.printTicket();
        } else {
            System.out.println("Not enough available seats. Available: " + selectedFlight.getAvailableSeats() + "\n");
        }
    }
    private static void cancelBooking(Scanner scanner) {
        System.out.print("Enter Booking ID to cancel: ");
        String bookingId = scanner.nextLine().trim().toUpperCase();
        Booking found = null;
        for (Booking b : bookings) {
            if (b.getBookingId().equalsIgnoreCase(bookingId)) {
                found = b;
                break;
            }
        }
        if (found != null) {
            found.getFlight().releaseSeat(found.getSeatsBooked());
            bookings.remove(found);
            System.out.println("Booking " + bookingId + " cancelled successfully. Seats refunded.\n");
        } else {
            System.out.println("Booking ID not found.\n");
        }
    }
    private static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings found.\n");
            return;
        }
        System.out.println("\n--- All Confirmed Bookings ---");
        for (Booking b : bookings) {
            b.printTicket();
        }
    }
}