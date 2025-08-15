// AirlineTicketReservation.java
import java.util.*;

// Base abstract class for different types of passengers
abstract class Passenger {
    private String name;
    private String passportNumber;

    public Passenger(String name, String passportNumber) {
        this.name = name;
        this.passportNumber = passportNumber;
    }

    public String getName() {
        return name;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    // Polymorphic method for ticket pricing
    public abstract double calculateTicketPrice(double basePrice);
}

// Economy passenger class
class EconomyPassenger extends Passenger {
    public EconomyPassenger(String name, String passportNumber) {
        super(name, passportNumber);
    }

    @Override
    public double calculateTicketPrice(double basePrice) {
        return basePrice; // No extra charges
    }
}

// Business passenger class
class BusinessPassenger extends Passenger {
    public BusinessPassenger(String name, String passportNumber) {
        super(name, passportNumber);
    }

    @Override
    public double calculateTicketPrice(double basePrice) {
        return basePrice * 1.5; // 50% extra for business
    }
}

// First class passenger class
class FirstClassPassenger extends Passenger {
    public FirstClassPassenger(String name, String passportNumber) {
        super(name, passportNumber);
    }

    @Override
    public double calculateTicketPrice(double basePrice) {
        return basePrice * 2.0; // Double price for first class
    }
}

// Flight class
class Flight {
    private String flightNumber;
    private String source;
    private String destination;
    private double basePrice;
    private Map<String, Boolean> seatMap;

    public Flight(String flightNumber, String source, String destination, double basePrice, int totalSeats) {
        this.flightNumber = flightNumber;
        this.source = source;
        this.destination = destination;
        this.basePrice = basePrice;
        this.seatMap = new HashMap<>();
        for (int i = 1; i <= totalSeats; i++) {
            seatMap.put("Seat-" + i, false); // false means available
        }
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public boolean isSeatAvailable(String seatNumber) {
        return seatMap.containsKey(seatNumber) && !seatMap.get(seatNumber);
    }

    public boolean bookSeat(String seatNumber) {
        if (isSeatAvailable(seatNumber)) {
            seatMap.put(seatNumber, true);
            return true;
        }
        return false;
    }
}

// Booking class
class Booking {
    private Passenger passenger;
    private Flight flight;
    private String seatNumber;
    private double ticketPrice;

    public Booking(Passenger passenger, Flight flight, String seatNumber) {
        this.passenger = passenger;
        this.flight = flight;
        this.seatNumber = seatNumber;
        this.ticketPrice = passenger.calculateTicketPrice(flight.getBasePrice());
    }

    public void displayBookingDetails() {
        System.out.println("Booking Successful!");
        System.out.println("Passenger: " + passenger.getName());
        System.out.println("Passport: " + passenger.getPassportNumber());
        System.out.println("Flight: " + flight.getFlightNumber());
        System.out.println("Seat: " + seatNumber);
        System.out.println("Ticket Price: $" + ticketPrice);
    }
}

// Main class for demonstration
public class AirlineTicketReservation {
    public static void main(String[] args) {
        Flight flight = new Flight("AI-202", "Delhi", "Mumbai", 5000, 5);

        Passenger p1 = new EconomyPassenger("John Doe", "P12345");
        Passenger p2 = new BusinessPassenger("Jane Smith", "P54321");
        Passenger p3 = new FirstClassPassenger("Mike Ross", "P67890");

        bookAndDisplay(flight, p1, "Seat-1");
        bookAndDisplay(flight, p2, "Seat-2");
        bookAndDisplay(flight, p3, "Seat-3");
    }

    private static void bookAndDisplay(Flight flight, Passenger passenger, String seatNumber) {
        if (flight.bookSeat(seatNumber)) {
            Booking booking = new Booking(passenger, flight, seatNumber);
            booking.displayBookingDetails();
            System.out.println();
        } else {
            System.out.println("Seat " + seatNumber + " is already booked.\n");
        }
    }
}
