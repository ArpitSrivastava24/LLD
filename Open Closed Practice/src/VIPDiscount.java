public class VIPDiscount implements DiscountCalculator {

    public String getType() {
        return "vip";
    }

    @Override
    public int calculateDiscount(String type) {
        // Implement the logic for calculating VIP discount based on type
        if ("vip".equalsIgnoreCase(type)) {
            return 30; // Example discount percentage for VIP
        }
        return 0; // No discount for other types
    }
}
