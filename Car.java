public class Car extends Vehicle {

    private int numberOfSeats;

    public Car(String id, String vehicleType, String brand, String model, double rate, int seats) {
        super(id, "Car" , brand, model, rate);
        this.numberOfSeats = seats;
    }

    @Override
    public double calculateRentalCost(int days) {
        return (getBaseRatePerDay() * days) + (numberOfSeats * 200 * days);
    }


}
