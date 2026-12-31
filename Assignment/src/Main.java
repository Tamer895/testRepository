public class Main {
    public static void main(String[] args) {
        // Inheritance
        Student student = new Student();
        student.sleep();
        student.learn();

        // Composition
        Car car = new Car();
        car.start();

        // Aggregation
        Driver driver = new Driver();
        car.setDriver(driver);
        car.move();

        car.setDriver(null);
        driver.drive();
    }
}
