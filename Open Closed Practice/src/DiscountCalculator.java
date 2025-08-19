public interface DiscountCalculator {
    String getType();
    int  calculateDiscount(String type);
}
