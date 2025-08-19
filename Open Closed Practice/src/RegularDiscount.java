public class RegularDiscount implements DiscountCalculator {

    public String getType() {
        return "regular";
    }

    @Override
    public int calculateDiscount(String type) {
        // Implement the logic for calculating regular discount based on type
        if ("regular".equalsIgnoreCase(type)) {
            return 10; // Example discount percentage for regular
        }
        return 0; // No discount for other types
    }

}
