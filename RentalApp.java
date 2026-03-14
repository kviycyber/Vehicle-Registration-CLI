import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class RentalApp {

    // ArrayLists
    private static ArrayList<Vehicle> vehicles = new ArrayList<>();

    private static double totalIncome = 0.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("==============================================");
            System.out.println("=== Vehicle Rental Management System ===");
            System.out.println("==============================================");
            System.out.println("[1] Add a Vehicle");
            System.out.println("[2] View All Vehicles");
            System.out.println("[3] Rent a Vehicle");
            System.out.println("[4] Return a Vehicle");
            System.out.println("[5] Search Vehicle by ID");
            System.out.println("[6] View Total Rental Income");
            System.out.println("[7] Sort Vehicles by Rate (Low to High)");
            System.out.println("[8] Exit");
            System.out.println();
            System.out.print("Enter choice: ");



            // Validation for Invalid menu selections
            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid Choice!! Please enter a number.");
                continue;

            }

            switch (choice) {
                case 1: addVehicle(scanner); break;
                case 2: viewAllVehicles(); break;
                case 3: rentVehicle(scanner); break;
                case 4: returnVehicle(scanner); break;
                case 5: searchVehicle(scanner); break;
                case 6: System.out.println("Total Income Rs: " + totalIncome); break;
                case 7: sortVehicles(); break;
                case 8: running = false; break;
                default: System.out.println("Invalid option. Try again.");
            }
        }
    }


    // Add Vehicles
    private static void addVehicle(Scanner scanner) {
        System.out.println("--------------------------");
        System.out.println("== Vehicles ==");
        System.out.println("--------------------------");
        System.out.println("[1]. Car");
        System.out.println("[2]. Bike");
        System.out.println("[3]. Van");
        System.out.print("Select Type: ");
        int type = Integer.parseInt(scanner.nextLine());
        System.out.println("--------------------------");


        System.out.print("Enter vehicle ID: ");
        String id = scanner.nextLine();

        // Validation for Unique ID
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equalsIgnoreCase(id)) {
                System.out.println("Error: Vehicle ID already exists!");
                return;
            }
        }

        System.out.print("Enter Brand: ");
        String brand = scanner.nextLine();
        System.out.print("Enter Model: ");
        String model = scanner.nextLine();

        // Validation for Numeric inputs
        try {
            System.out.print("Enter Base Rate Rs: ");
            double rate = Double.parseDouble(scanner.nextLine());

            if (type == 1) {
                System.out.print("Enter Seats: ");
                int seats = Integer.parseInt(scanner.nextLine());
                vehicles.add(new Car(id, "Car" , brand, model, rate, seats));
            } else if (type == 2) {
                System.out.print("Enter Engine Capacity (CC): ");
                int cc = Integer.parseInt(scanner.nextLine());
                vehicles.add(new Bike(id, "Bike" , brand, model, rate, cc));
            } else if (type == 3) {
                System.out.print("Enter Cargo Capacity (Kg): ");
                double cargo = Double.parseDouble(scanner.nextLine());
                vehicles.add(new Van(id, "Van" , brand, model, rate, cargo));
            }
            System.out.println("--- Vehicle added successfully ---");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format!!, Operation cancelled.");
        }
    }

    // View All Vehicles
    private static void viewAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the DataBase.");
        } else {
            System.out.println("--------------------------");
            System.out.println("== Vehicle List ==");
            System.out.println("--------------------------");


            for (Vehicle v : vehicles) {
                v.displayDetails();

            }
        }
    }

    // Rent a Vehicle
    private static void rentVehicle(Scanner scanner) {
        System.out.println("--------------------------");
        System.out.print("Enter Vehicle ID to Rent: ");
        String id = scanner.nextLine();
        Vehicle v = findVehicle(id);

        if (v != null) {
            if (!v.isAvailable()) {
                System.out.println("This vehicle is not available to rent.");
                return;
            }
            try {
                System.out.print("Enter Rental Duration in Days: ");
                int days = Integer.parseInt(scanner.nextLine());

                if (days <= 0) {
                    System.out.println("Days has to be in a positive Number.");
                    return;
                }

                // Polymorphism
                double cost = v.calculateRentalCost(days);
                totalIncome += cost;
                v.setAvailable(false);

                System.out.println("\nRented successfully! Total Cost Rs: " + cost);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Duration.");
            }

        } else {
            System.out.println("\nVehicle not found in our DataBase.");
        }
    }

    // Return a Vehicle
    private static void returnVehicle(Scanner scanner) {
        System.out.print("Enter Vehicle ID to Return: ");
        String id = scanner.nextLine();
        Vehicle v = findVehicle(id);

        if (v != null) {
            if (v.isAvailable()) {
                System.out.println("\nThis vehicle is not rented.");
            } else {
                v.setAvailable(true);
                System.out.println("\n--- Vehicle returned successfully ---");
            }
        } else {
            System.out.println("\nVehicle not found.");
        }
    }

    private static void searchVehicle(Scanner scanner) {
        System.out.print("Enter Vehicle ID: ");
        String id = scanner.nextLine();
        Vehicle v = findVehicle(id);
        if (v != null) v.displayDetails();
        else
            System.out.println("\nVehicle not found in our DataBase.");
    }

    // Challenge: Sorting Mechanism
    private static void sortVehicles() {
        Collections.sort(vehicles, Comparator.comparingDouble(Vehicle::getBaseRatePerDay));
        System.out.println("\nVehicles sorted by Base Rate (Low to High):");
        System.out.println();
        viewAllVehicles();
    }


    private static Vehicle findVehicle(String id) {
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equalsIgnoreCase(id)) return v;
        }

        return null;

    }

}
