package com.ReservationSystem;

public class Flight {
    private String flightNumber;
    private String origin;
    private String destination;
    private String departureTime;
    private int totalSeats;
    private int availableSeats;
    private double price;
    public Flight(String flightNumber, String origin, String destination, String departureTime, int totalSeats, double price) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.price = price;
    }
    public String getFlightNumber() { return flightNumber; }
    public String getOrigin() { return origin; }
    public String getDestination() { return destination; }
    public String getDepartureTime() { return departureTime; }
    public int getTotalSeats() { return totalSeats; }
    public int getAvailableSeats() { return availableSeats; }
    public double getPrice() { return price; }
    public boolean bookSeat(int count) {
        if (count > 0 && count <= availableSeats) {
            availableSeats -= count;
            return true;
        }
        return false;
    }
    public void releaseSeat(int count) {
        availableSeats = Math.min(totalSeats, availableSeats + count);
    }
    @Override
    public String toString() {
        return String.format("%-8s | %-12s -> %-12s | %-8s | Seats: %2d/%2d | Price: %.2f",
                flightNumber, origin, destination, departureTime, availableSeats, totalSeats, price);
    }
}
