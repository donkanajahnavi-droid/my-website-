# Ride Booking System Using Java Collection Framework

A console-based Java application that demonstrates basic ride booking operations using the **Java Collection Framework**.

## Project overview

The application lets an administrator:
- Register riders and drivers with unique IDs.
- Display registered rider and driver details.
- Accept ride requests and process them in First-In-First-Out (FIFO) order.
- Assign an available driver using distance and rating priority.
- Calculate ride fares using a base fare and distance-based rate.
- Complete rides, record a driver rating, and maintain trip history.

This is an educational, in-memory project. It does not include a database, GPS tracking, web or mobile interface, or real online payment processing.

## Technologies

- Java 17 (JDK 17)
- `HashMap` for rider and driver lookup by ID
- `Queue` / `LinkedList` for pending ride requests in FIFO order
- `PriorityQueue` for available-driver selection
- `ArrayList` for completed ride history
- Git and GitHub for version control

## Repository structure

```text
ride-booking-system/
├── src/
│   ├── UserDetails.java
│   ├── DriverDetails.java
│   ├── RideBooking.java
│   ├── FareCalculation.java
│   ├── PaymentSystem.java
│   └── MainApplication.java
├── .gitignore
└── README.md
```

## Requirements

Install JDK 17 or later. Confirm Java and the Java compiler are available:

```bash
java -version
javac -version
```

## Compile and run

From the repository's root directory:

```bash
javac -d out src/*.java
java -cp out MainApplication
```

## Menu

```text
1. Register Rider
2. Register Driver
3. Display Riders
4. Display Drivers
5. Request a Ride
6. Process Next Ride Request
7. Complete Ride
8. View Trip History
0. Exit
```

## Collection Framework usage

| Collection | Purpose |
|---|---|
| `HashMap<Integer, UserDetails>` | Stores and finds riders using rider IDs |
| `HashMap<Integer, DriverDetails>` | Stores and finds drivers using driver IDs |
| `Queue<RideBooking>` | Maintains pending ride requests in FIFO order |
| `PriorityQueue<DriverDetails>` | Selects an available driver by pickup distance, then rating |
| `ArrayList<RideBooking>` | Stores completed rides for trip history |

## Fare calculation

The demonstration fare is calculated as:

```text
Fare = Base Fare + (Distance × Rate per km)
Base Fare = Rs. 50
Rate per km = Rs. 12
```

## Notes

- Rider, driver, request, and trip data exist only while the program is running.
- Driver matching uses the pickup-distance and rating values entered during registration; it does not use live GPS.
- The payment component displays a demo payment summary only. It does not process real transactions.
- A driver is returned to the available-driver priority queue after the ride is completed.

## Author

Dhulapelli Nikhil (25X01A05AH)  
Project: Ride Booking System Using Java Collection Framework
