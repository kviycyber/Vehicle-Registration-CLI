public abstract class Vehicle {

    // Encapsulation
    private String vehicleId;
    private String vehicleType;
    private String brand;
    private String model;
    private double baseRatePerDay;
    private boolean isAvailable;

    // Constructor
    public Vehicle(String vehicleId, String vehicleType, String brand, String model, double baseRatePerDay) {
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.brand = brand;
        this.model = model;
        this.baseRatePerDay = baseRatePerDay;
        this.isAvailable = true;

    }

    // Polymorphism
    public abstract double calculateRentalCost(int days);

    // Getters
    public String getVehicleId() { return vehicleId; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getBaseRatePerDay() { return baseRatePerDay; }
    public boolean isAvailable() { return isAvailable; }

    //Setters
    public void setAvailable(boolean available) { isAvailable = available; }

    // DisplayMethod
    public void displayDetails() {
        System.out.println("--------------------------");
        System.out.println("ID: " + vehicleId );
        System.out.println("Vehicle Type : " + vehicleType);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Rate Rs: " + baseRatePerDay + "/day" );
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
        System.out.println("=====================================");


    }
}
