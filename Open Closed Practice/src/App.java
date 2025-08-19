public class App {
    public static void main(String[] args) throws Exception {
        DiscountRegistry registry = new DiscountRegistry();
        registry.register(new RegularDiscount());
        registry.register(new PremiumDiscount());   
        registry.register(new VIPDiscount()); 

        DiscountCalculator regularDiscount = registry.getCalculator("regular");
        System.out.println("Regular Discount: " + regularDiscount.calculateDiscount("regular") + "%");

        DiscountCalculator premiumDiscount = registry.getCalculator("premium"); 
        System.out.println("Premium Discount: " + premiumDiscount.calculateDiscount("premium") + "%");
        DiscountCalculator vipDiscount = registry.getCalculator("vip");
        System.out.println("VIP Discount: " + vipDiscount.calculateDiscount("vip") + "%");
}
}
