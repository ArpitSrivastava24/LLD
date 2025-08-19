public class Penguin implements Bird{

    //Method which throws UnsupportedOperationException
    // @Override
    // public void fly() {
    //     throw new UnsupportedOperationException("Penguins cannot fly");
    // }

    // Penguins do not implement fly method, hence they cannot fly
    // This is in line with the Liskov Substitution Principle

    @Override
    public void eat() {
        System.out.println("Penguin is eating");
    }       
    @Override
    public void sleep() {   
        System.out.println("Penguin is sleeping");
    }   

}
