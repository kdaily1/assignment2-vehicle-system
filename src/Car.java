public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); // constructor chaining
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine started: " + getBrand());
    }

    @Override
    public void stopEngine() {
        System.out.println("Car engine stopped: " + getBrand());
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Type: Car, doors=" + doors + ", fuel=" + fuelType);
    }
}