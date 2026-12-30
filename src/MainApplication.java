import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;

public class MainApplication {
    private static final Map<Integer, UserDetails> riders = new HashMap<>();
    private static final Map<Integer, DriverDetails> drivers = new HashMap<>();
    private static final Queue<RideBooking> rideRequests = new LinkedList<>();
    private static final PriorityQueue<DriverDetails> availableDrivers =
            new PriorityQueue<>(Comparator
                    .comparingDouble(DriverDetails::getDistanceFromPickup)
                    .thenComparing(Comparator.comparingDouble(DriverDetails::getRating).reversed()));
    private static final ArrayList<RideBooking> rideHistory = new ArrayList<>();
    private static final Map<Integer, RideBooking> activeRides = new HashMap<>();
    private static int nextRideId = 1001;

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int choice;
            do {
                printMenu();
                choice = readInt(sc, "Enter your choice: ");
                switch (choice) {
                    case 1 -> registerRider(sc);
                    case 2 -> registerDriver(sc);
                    case 3 -> displayRiders();
                    case 4 -> displayDrivers();
                    case 5 -> requestRide(sc);
                    case 6 -> processNextRequest();
                    case 7 -> completeRide(sc);
                    case 8 -> displayRideHistory();
                    case 0 -> System.out.println("Thank you for using Ride Booking System.");
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } while (choice != 0);
        }
    }

    private static void printMenu() {
        System.out.println("\\n========== RIDE BOOKING SYSTEM ==========");
        System.out.println("1. Register Rider");
        System.out.println("2. Register Driver");
        System.out.println("3. Display Riders");
        System.out.println("4. Display Drivers");
        System.out.println("5. Request a Ride");
        System.out.println("6. Process Next Ride Request");
        System.out.println("7. Complete Ride");
        System.out.println("8. View Trip History");
        System.out.println("0. Exit");
    }

    private static void registerRider(Scanner sc) {
        int id = readInt(sc, "Enter rider ID: ");
        if (riders.containsKey(id)) {
            System.out.println("Rider ID already exists.");
            return;
        }
        String name = readText(sc, "Enter rider name: ");
        String phone = readText(sc, "Enter phone number: ");
        riders.put(id, new UserDetails(id, name, phone));
        System.out.println("Rider registered successfully.");
    }

    private static void registerDriver(Scanner sc) {
        int id = readInt(sc, "Enter driver ID: ");
        if (drivers.containsKey(id)) {
            System.out.println("Driver ID already exists.");
            return;
        }
        String name = readText(sc, "Enter driver name: ");
        String phone = readText(sc, "Enter phone number: ");
        double rating = readDouble(sc, "Enter driver rating (1-5): ");
        double distance = readDouble(sc, "Enter distance from pickup in km: ");
        if (rating < 1 || rating > 5 || distance < 0) {
            System.out.println("Invalid rating or distance.");
            return;
        }
        DriverDetails driver = new DriverDetails(id, name, phone, rating, distance);
        drivers.put(id, driver);
        availableDrivers.offer(driver);
        System.out.println("Driver registered and marked available.");
    }

    private static void displayRiders() {
        System.out.println("\\n------------- RIDER LIST --------------");
        if (riders.isEmpty()) {
            System.out.println("No riders registered.");
            return;
        }
        for (UserDetails rider : riders.values()) System.out.println(rider);
    }

    private static void displayDrivers() {
        System.out.println("\\n------------- DRIVER LIST -------------");
        if (drivers.isEmpty()) {
            System.out.println("No drivers registered.");
            return;
        }
        for (DriverDetails driver : drivers.values()) System.out.println(driver);
    }

    private static void requestRide(Scanner sc) {
        int riderId = readInt(sc, "Enter rider ID: ");
        UserDetails rider = riders.get(riderId);
        if (rider == null) {
            System.out.println("Rider not found.");
            return;
        }
        String pickup = readText(sc, "Enter pickup location: ");
        String drop = readText(sc, "Enter drop location: ");
        double distance = readDouble(sc, "Enter trip distance in km: ");
        if (distance <= 0) {
            System.out.println("Distance must be greater than zero.");
            return;
        }
        RideBooking ride = new RideBooking(nextRideId++, rider, pickup, drop, distance);
        rideRequests.offer(ride);
        System.out.println("Ride request added to queue. Ride ID: " + ride.getRideId());
    }

    private static void processNextRequest() {
        if (rideRequests.isEmpty()) {
            System.out.println("No pending ride requests.");
            return;
        }
        if (availableDrivers.isEmpty()) {
            System.out.println("No driver available. Request remains in the queue.");
            return;
        }
        RideBooking ride = rideRequests.poll();
        DriverDetails driver = availableDrivers.poll();
        driver.setAvailable(false);
        ride.assignDriver(driver);
        activeRides.put(ride.getRideId(), ride);
        System.out.println("Driver assigned successfully.");
        System.out.println(ride);
    }

    private static void completeRide(Scanner sc) {
        int rideId = readInt(sc, "Enter ride ID to complete: ");
        RideBooking ride = activeRides.remove(rideId);
        if (ride == null) {
            System.out.println("Active ride not found.");
            return;
        }
        double rating = readDouble(sc, "Rate the driver (1-5): ");
        if (rating < 1 || rating > 5) {
            activeRides.put(rideId, ride);
            System.out.println("Rating must be between 1 and 5. Ride is still active.");
            return;
        }
        ride.complete(rating);
        ride.getDriver().setAvailable(true);
        availableDrivers.offer(ride.getDriver());
        rideHistory.add(ride);
        PaymentSystem.showPaymentSummary(ride);
        System.out.println("Ride completed and saved to trip history.");
    }

    private static void displayRideHistory() {
        System.out.println("\\n------------- COMPLETED TRIPS ------------");
        if (rideHistory.isEmpty()) {
            System.out.println("No completed rides available.");
            return;
        }
        for (RideBooking ride : rideHistory) System.out.println(ride);
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) return sc.nextInt();
            System.out.println("Please enter a valid whole number.");
            sc.next();
        }
    }

    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) return sc.nextDouble();
            System.out.println("Please enter a valid number.");
            sc.next();
        }
    }

    private static String readText(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
}
