public class DriverDetails {
    private final int driverId;
    private final String name;
    private final String phone;
    private double rating;
    private double distanceFromPickup;
    private boolean available;

    public DriverDetails(int driverId, String name, String phone,
                         double rating, double distanceFromPickup) {
        this.driverId = driverId;
        this.name = name;
        this.phone = phone;
        this.rating = rating;
        this.distanceFromPickup = distanceFromPickup;
        this.available = true;
    }

    public int getDriverId() { return driverId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public double getRating() { return rating; }
    public double getDistanceFromPickup() { return distanceFromPickup; }
    public boolean isAvailable() { return available; }

    public void setAvailable(boolean available) { this.available = available; }
    public void setDistanceFromPickup(double distance) { this.distanceFromPickup = distance; }

    public void updateRating(double newRating) {
        if (newRating >= 1 && newRating <= 5) {
            rating = (rating + newRating) / 2.0;
        }
    }

    @Override
    public String toString() {
        return driverId + " | " + name + " | " + phone
                + " | Rating: " + String.format("%.1f", rating)
                + " | Pickup distance: " + String.format("%.1f km", distanceFromPickup)
                + " | " + (available ? "Available" : "On trip");
    }
}
