import java.util.ArrayList;

public class ParkingManager {

    private ArrayList<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        System.out.println("Vehicle parked successfully.");
    }

    public void removeVehicle(String vehicleNumber) {

        for (Vehicle vehicle : vehicles) {

            if (vehicle.getVehicleNumber().equals(vehicleNumber)) {
                vehicles.remove(vehicle);
                System.out.println("Vehicle removed successfully.");
                return;
            }
        }

        System.out.println("Vehicle not found.");
    }

    public void displayVehicles() {

        if (vehicles.isEmpty()) {
            System.out.println("No parked vehicles.");
            return;
        }

        for (Vehicle vehicle : vehicles) {
            System.out.println("------------------");
            vehicle.displayInfo();
        }
    }
}