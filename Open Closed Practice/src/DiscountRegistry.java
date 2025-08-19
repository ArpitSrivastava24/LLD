import java.util.HashMap;
import java.util.Map;

public class DiscountRegistry {
    //Registry Pattern to manage discount calculators and prevent tight coupling and OCP violations
    // This registry allows for easy addition of new discount types without modifying existing code.
    private Map<String, DiscountCalculator> discountCalculators=new HashMap<>();

     public void register(DiscountCalculator calculator) {
        discountCalculators.put(calculator.getType(), calculator);
    }

    // Fetch by type
    public DiscountCalculator getCalculator(String type) {
        return discountCalculators.get(type);
    }

}
