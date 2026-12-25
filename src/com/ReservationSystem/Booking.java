package com.ReservationSystem;

import java.time.LocalDate;

public class Booking {
    private String bookingId;
    private String passengerName;
    private Flight flight;
    private int seatsBooked;
    private double totalFare;
    private LocalDate bookingDate;
    public Booking(String bookingId, String passengerName, Flight flight, int seatsBooked) {
        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.flight = flight;
        this.seatsBooked = seatsBooked;
        this.totalFare = flight.getPrice() * seatsBooked;
        this.bookingDate = LocalDate.now();
    }
    public String getBookingId() { return bookingId; }
    public String getPassengerName() { return passengerName; }
    public Flight getFlight() { return flight; }
    public int getSeatsBooked() { return seatsBooked; }
    public double getTotalFare() { return totalFare; }
    public LocalDate getBookingDate() { return bookingDate; }
    public void printTicket() {
        System.out.println("\n==========================================");
        System.out.println("              BOARDING PASS               ");
        System.out.println("==========================================");
        System.out.printf("Booking ID     : %s%n", bookingId);
        System.out.printf("Booking Date   : %s%n", bookingDate);
        System.out.printf("Passenger Name : %s%n", passengerName);
        System.out.println("------------------------------------------");
        System.out.printf("Flight         : %s%n", flight.getFlightNumber());
        System.out.printf("Route          : %s -> %s%n", flight.getOrigin(), flight.getDestination());
        System.out.printf("Departure      : %s%n", flight.getDepartureTime());
        System.out.printf("Seats Booked   : %d%n", seatsBooked);
        System.out.println("------------------------------------------");
        System.out.printf("TOTAL FARE     : %.2f%n", totalFare);
        System.out.println("==========================================\n");
    }
}
