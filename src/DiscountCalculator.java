/**
 * Simple discount calculator - used as the sample input for the AI test generator.
 * Deliberately includes a couple of edge cases (unknown tier, negative amounts)
 * worth testing, so the generated tests have something real to catch.
 */
public class DiscountCalculator {

    public double calculateDiscount(double orderTotal, String customerTier) {
        double discountRate;
        switch (customerTier) {
            case "GOLD":
                discountRate = 0.15;
                break;
            case "SILVER":
                discountRate = 0.10;
                break;
            case "BRONZE":
                discountRate = 0.05;
                break;
            default:
                discountRate = 0.0;
        }

        if (orderTotal < 0) {
            throw new IllegalArgumentException("Order total cannot be negative");
        }

        return orderTotal - (orderTotal * discountRate);
    }
}
