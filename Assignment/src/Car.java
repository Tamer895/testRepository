public class Car {
    private final Engine engine = new Engine();
    private Driver driver;

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public void start() {
        engine.start();
    }

    public void move() {
        if (driver != null) {
            driver.drive();
        }
    }
}
