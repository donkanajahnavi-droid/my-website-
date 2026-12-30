public class RideBooking {
    public enum Status { REQUESTED, ON_TRIP, COMPLETED, CANCELLED }

    private final int rideId;
    private final UserDetails rider;
    private final String pickup;
    private final String drop;
    private final double distanceKm;
    private DriverDetails driver;
    private double fare;
    private Status status;
    private double riderRating;

    public RideBooking(int rideId, UserDetails rider, String pickup,
                       String drop, double distanceKm) {
        this.rideId = rideId;
        this.rider = rider;
        this.pickup = pickup;
        this.drop = drop;
        this.distanceKm = distanceKm;
        this.status = Status.REQUESTED;
    }

    public int getRideId() { return rideId; }
    public UserDetails getRider() { return rider; }
    public String getPickup() { return pickup; }
    public String getDrop() { return drop; }
    public double getDistanceKm() { return distanceKm; }
    public DriverDetails getDriver() { return driver; }
    public double getFare() { return fare; }
    public Status getStatus() { return status; }

    public void assignDriver(DriverDetails driver) {
        this.driver = driver;
        this.status = Status.ON_TRIP;
        this.fare = FareCalculation.calculateFare(distanceKm);
    }

    public void complete(double rating) {
        this.riderRating = rating;
        this.status = Status.COMPLETED;
        if (driver != null) driver.updateRating(rating);
    }

    @Override
    public String toString() {
        String driverName = driver == null ? "Not assigned" : driver.getName()
                + " (ID " + driver.getDriverId() + ")";
        return "Ride " + rideId + " | Rider: " + rider.getName()
                + " | " + pickup + " to " + drop
                + " | " + distanceKm + " km | Driver: " + driverName
                + " | Fare: Rs. " + String.format("%.2f", fare)
                + " | Status: " + status;
    }
}
