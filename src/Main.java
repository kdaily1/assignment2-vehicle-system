public class Main {
    public static void main(String[] args) {
        Driver d1 = new Driver("Alice Johnson", "DL-001");
        Driver d2 = new Driver("Bob Smith", "DL-002");

        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle moto = new Motorcycle("Yamaha", 2019, false);
        Truck truck = new Truck("Volvo", 2021, 12.5, 6);

        car.setDriver(d1);
        moto.setDriver(d1);   
        truck.setDriver(d2);

        Vehicle[] vehicles = { car, moto, truck };

        System.out.println("===== VEHICLE OPERATIONS =====");
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            if (v.getDriver() != null) {
                v.getDriver().displayDriverInfo();
            }
            v.stopEngine();
            System.out.println();
        }
    }
}