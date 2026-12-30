public final class FareCalculation {
    private static final double BASE_FARE = 50.0;
    private static final double RATE_PER_KM = 12.0;

    private FareCalculation() { }

    public static double calculateFare(double distanceKm) {
        if (distanceKm <= 0) {
            throw new IllegalArgumentException("Distance must be greater than zero.");
        }
        return BASE_FARE + (distanceKm * RATE_PER_KM);
    }

    public static double getBaseFare() { return BASE_FARE; }
    public static double getRatePerKm() { return RATE_PER_KM; }
}
