public class Car extends Vehicle {

    public Car(String vehicleNumber, String ownerName) {
        super(vehicleNumber, ownerName);
    }

    @Override
    public void displayInfo() {
        System.out.println("Vehicle Type: Car");
        super.displayInfo();
    }
}