import java.util.*;

// Train class
class Train {
    int trainNo;
    String trainName;
    String source;
    String destination;
    int seats;
    double fare;

    Train(int trainNo, String trainName, String source, String destination, int seats, double fare) {
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.seats = seats;
        this.fare = fare;
    }

    void displayTrain() {
        System.out.println(trainNo + " | " + trainName + " | " + source + " -> " + destination + 
                           " | Seats: " + seats + " | Fare: " + fare);
    }
}

// Booking class
class Booking {
    String customerName;
    Train train;
    int seatsBooked;
    double totalFare;

    Booking(String customerName, Train train, int seatsBooked) {
        this.customerName = customerName;
        this.train = train;
        this.seatsBooked = seatsBooked;
        this.totalFare = seatsBooked * train.fare;
        // reduce seats from train
        train.seats -= seatsBooked;
    }

    void displayBooking() {
        System.out.println("\n--- Booking Details ---");
        System.out.println("Customer: " + customerName);
        System.out.println("Train: " + train.trainName + " (" + train.trainNo + ")");
        System.out.println("From: " + train.source + " To: " + train.destination);
        System.out.println("Seats Booked: " + seatsBooked);
        System.out.println("Total Fare: " + totalFare);
    }
}

// Main System
public class TrainTicketBookingSystem {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Train> trains = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {
        // Preloaded trains
        trains.add(new Train(101, "Express 1", "Delhi", "Mumbai", 50, 1200));
        trains.add(new Train(102, "Express 2", "Delhi", "Kolkata", 40, 1500));
        trains.add(new Train(103, "Superfast", "Delhi", "Chennai", 60, 2000));

        int choice;
        do {
            System.out.println("\n=== Train Ticket Booking System ===");
            System.out.println("1. Show Available Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. Show All Bookings");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: showTrains(); break;
                case 2: bookTicket(); break;
                case 3: showBookings(); break;
                case 4: cancelTicket(); break;
                case 5: System.out.println("Exiting system..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while(choice != 5);
    }

    // Show all trains
    static void showTrains() {
        System.out.println("\n--- Available Trains ---");
        for(Train t : trains) {
            t.displayTrain();
        }
    }

    // Book ticket
    static void bookTicket() {
        showTrains();
        System.out.print("Enter Train No: ");
        int tno = sc.nextInt();
        Train selected = null;
        for(Train t : trains) {
            if(t.trainNo == tno) {
                selected = t;
                break;
            }
        }

        if(selected == null) {
            System.out.println("Invalid train number!");
            return;
        }

        System.out.print("Enter Customer Name: ");
        sc.nextLine();
        String name = sc.nextLine();
        System.out.print("Enter number of seats: ");
        int seats = sc.nextInt();

        if(seats <= 0 || seats > selected.seats) {
            System.out.println("Not enough seats available!");
            return;
        }

        Booking b = new Booking(name, selected, seats);
        bookings.add(b);
        b.displayBooking();
    }

    // Show all bookings
    static void showBookings() {
        if(bookings.isEmpty()) {
            System.out.println("No bookings available.");
        } else {
            for(Booking b : bookings) {
                b.displayBooking();
            }
        }
    }

    // Cancel ticket
    static void cancelTicket() {
        System.out.print("Enter Customer Name to cancel booking: ");
        sc.nextLine();
        String name = sc.nextLine();

        Booking cancel = null;
        for(Booking b : bookings) {
            if(b.customerName.equalsIgnoreCase(name)) {
                cancel = b;
                break;
            }
        }

        if(cancel == null) {
            System.out.println("Booking not found!");
        } else {
            cancel.train.seats += cancel.seatsBooked; // add seats back
            bookings.remove(cancel);
            System.out.println("Booking cancelled successfully!");
        }
    }
}
