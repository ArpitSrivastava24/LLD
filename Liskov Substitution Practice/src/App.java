public class App {
    public static void main(String[] args) throws Exception {
        // Create instances of Sparrow and Penguin
        FlyableBird sparrow = new Sparrow();
        Bird penguin = new Penguin();

        // Sparrow can fly, eat, and sleep
        sparrow.fly();
        sparrow.eat();
        sparrow.sleep();

        // Penguin can eat and sleep, but cannot fly
        penguin.eat();
        penguin.sleep();

        // Uncommenting the following line would cause a compile-time error
        // penguin.fly(); // This line is not valid since Penguin does not implement FlyableBird
    }
}
