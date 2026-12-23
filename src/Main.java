public class Main {
    public static void main(String[] args) {
        Driver d1 = new Driver("Alex", "KZ-112233");
        Driver d2 = new Driver("Madina", "KZ-445566");

        Car car = new Car("Toyota", 2021, 4, "Hybrid");
        Motorcycle moto = new Motorcycle("Yamaha", 2022, false);
        Truck truck = new Truck("Volvo", 2019, 18.5, 4);

        car.setDriver(d1);
        truck.setDriver(d1);
        moto.setDriver(d2);

        Vehicle[] vehicles = { car, moto, truck };

        for (Vehicle v : vehicles) {
            if (v == null) continue;
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            v.displayDriver();
            System.out.println();
        }
    }
}
