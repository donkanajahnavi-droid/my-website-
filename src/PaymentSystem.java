public final class PaymentSystem {
    private PaymentSystem() { }

    // Demonstration-only payment confirmation; no real money is transferred.
    public static void showPaymentSummary(RideBooking ride) {
        System.out.println("Demo payment recorded for Ride ID " + ride.getRideId()
                + ": Rs. " + String.format("%.2f", ride.getFare()));
        System.out.println("No online payment or banking transaction is processed.");
    }
}
