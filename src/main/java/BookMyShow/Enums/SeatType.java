package BookMyShow.Enums;

public enum SeatType {
    REGULAR(1.0),
    GOLD(1.5),
    PREMIUM(2.0);

    // Field to store the multiplier
    private final double priceMultiplier;

    // Constructor to initialize the multiplier
    SeatType(double priceMultiplier) {
        this.priceMultiplier = priceMultiplier;
    }

    // Getter for the multiplier
    public double getPriceMultiplier() {
        return priceMultiplier;
    }

    // Calculate final price based on base price
    public int calculatePrice(int basePrice) {
        return (int) (basePrice * priceMultiplier);
    }
}