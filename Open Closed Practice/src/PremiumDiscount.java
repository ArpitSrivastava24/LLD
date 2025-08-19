public class PremiumDiscount implements DiscountCalculator {

    public String getType() {
        return "premium";
    }

    @Override
    public int calculateDiscount(String type) {
        // Implement the logic for calculating premium discount based on type
        if ("premium".equalsIgnoreCase(type)) {
            return 20; // Example discount percentage for premium
        }
        return 0; // No discount for other types
    }

}
