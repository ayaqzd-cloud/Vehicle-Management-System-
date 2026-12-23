public abstract class Vehicle {
    protected String brand;
    protected int year;
    Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle Info: Brand=" + brand + ", Year=" + year);
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
        if (driver != null) {
            driver.addVehicle(this);
        }
    }

    public void displayDriver() {
        if (driver == null) {
            System.out.println("Driver: none");
        } else {
            driver.displayDriverInfo();
        }
    }
}
