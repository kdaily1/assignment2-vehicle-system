public abstract class Vehicle {
    private String brand;
    private int year;
    protected Driver driver; 
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }

    public String getBrand() { return brand; }
    public int getYear() { return year; }
    public Driver getDriver() { return driver; }

    public void setDriver(Driver d) {
        if (d == null) throw new IllegalArgumentException("Driver cannot be null");
        this.driver = d;
    }
}