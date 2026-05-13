public class Bike extends Vehicle {

    public Bike(String vehicleNumber, String ownerName) {
        super(vehicleNumber, ownerName);
    }

    @Override
    public void displayInfo() {
        System.out.println("Vehicle Type: Bike");
        super.displayInfo();
    }
}