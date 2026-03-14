public class Van extends Vehicle {

    private double cargoCapacityKG;

    public Van(String id, String vehicleType, String brand, String model, double rate, double cargo) {
        super(id, "Van", brand, model, rate);
        this.cargoCapacityKG = cargo;
    }

    @Override
    public double calculateRentalCost(int days) {
        return (getBaseRatePerDay() * days) + (cargoCapacityKG * 0.2 * days);
    }

}
