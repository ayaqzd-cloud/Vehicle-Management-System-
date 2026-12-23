import java.util.ArrayList;
import java.util.List;

public class Driver {
    private String name;
    private String licenseNumber;
    private List<Vehicle> vehicles = new ArrayList<>();

    public Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null && !vehicles.contains(vehicle)) {
            vehicles.add(vehicle);
        }
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " (License: " + licenseNumber + ", Vehicles: " + vehicles.size() + ")");
    }
}
