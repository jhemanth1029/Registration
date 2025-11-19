

import java.util.*;

class Flight {
    String flightNumber;
    String airline;
    String source;
    String destination;
    String departureTime;
    int seatsAvailable;
    double price;

    Flight(String flightNumber, String airline, String source, String destination,
           String departureTime, int seatsAvailable, double price) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.seatsAvailable = seatsAvailable;
        this.price = price;
    }

    public void displayInfo() {
        System.out.println("Flight Number: " + flightNumber);
        System.out.println("Airline: " + airline);
        System.out.println("From: " + source + " To: " + destination);
        System.out.println("Departure: " + departureTime);
        System.out.println("Seats Available: " + seatsAvailable);
        System.out.println("Price: Rs." + price);
        System.out.println("-----------------------------");
    }
}

class User {
    String username;
    String password;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

class Booking {
    String username;
    Flight flight;

    Booking(String username, Flight flight) {
        this.username = username;
        this.flight = flight;
    }
}

public class Registration {
    static Scanner scanner = new Scanner(System.in);
    static List<Flight> flights = new ArrayList<>();
    static List<User> users = new ArrayList<>();
    static List<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {
        seedFlights();
        while (true) {
            System.out.println("\nWelcome to Airlines Reservation System");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    static void seedFlights() {
        flights.add(new Flight("AI101", "Air India", "Delhi", "Mumbai", "2025-06-01 10:00", 50, 5000));
        flights.add(new Flight("6E202", "IndiGo", "Bangalore", "Chennai", "2025-06-02 15:00", 30, 2500));
        flights.add(new Flight("SG303", "SpiceJet", "Hyderabad", "Kolkata", "2025-06-03 18:00", 40, 4000));
        flights.add(new Flight("Hv404", "Indigo", "Kurnool", "Vishakapatnam", "2025-06-04 02:00", 50, 1200));
        flights.add(new Flight("Vk505", "Indigo", "Kurnool", "Tirupathi", "2025-06-04 02:35", 60, 1100));
    }

    static void register() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        users.add(new User(username, password));
        System.out.println("Registration successful!");
    }

    static void login() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        for (User user : users) {
            if (user.username.equals(username) && user.password.equals(password)) {
                userMenu(username);
                return;
            }
        }
        System.out.println("Login failed. Invalid credentials.");
    }

    static void userMenu(String username) {
        while (true) {
            System.out.println("\nWelcome, " + username);
            System.out.println("1. View Flights");
            System.out.println("2. Book Flight");
            System.out.println("3. View My Bookings");
            System.out.println("4. Logout");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    viewFlights();
                    break;
                case 2:
                    bookFlight(username);
                    break;
                case 3:
                    viewBookings(username);
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    static void viewFlights() {
        for (Flight flight : flights) {
            flight.displayInfo();
        }
    }

    static void bookFlight(String username) {
        System.out.print("Enter Flight Number to book: ");
        String flightNumber = scanner.nextLine();
        for (Flight flight : flights) {
            if (flight.flightNumber.equalsIgnoreCase(flightNumber)) {
                if (flight.seatsAvailable > 0) {
                    bookings.add(new Booking(username, flight));
                    flight.seatsAvailable--;
                    System.out.println("Booking successful!");
                } else {
                    System.out.println("No seats available on this flight.");
                }
                return;
            }
        }
        System.out.println("Flight not found.");
    }

    static void viewBookings(String username) {
        System.out.println("\nYour Bookings:");
        boolean found = false;
        for (Booking booking : bookings) {
            if (booking.username.equals(username)) {
                booking.flight.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No bookings found.");
        }
    }
}
