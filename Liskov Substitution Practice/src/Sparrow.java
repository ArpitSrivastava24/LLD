public class Sparrow implements FlyableBird {

    // Method that allows Sparrow to fly
    @Override
    public void fly() {
        System.out.println("Sparrow is flying");
    }

    @Override
    public void eat() {
        System.out.println("Sparrow is eating");
    }
    @Override
    public void sleep() {
        System.out.println("Sparrow is sleeping");
    }

}
