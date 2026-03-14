public class Bike extends Vehicle {

    private int engineCapacityCC;

    public Bike(String id, String vehicleType, String brand, String model, double rate, int cc) {
        super(id, "Bike", brand, model, rate);
        this.engineCapacityCC = cc;
    }

    @Override
    public double calculateRentalCost(int days) {
        return (getBaseRatePerDay() * days) + (engineCapacityCC * 0.5 * days);
    }

}
