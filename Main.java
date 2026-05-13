import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ParkingManager manager = new ParkingManager();

        while (true) {

            System.out.println("\n===== PARKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Park Car");
            System.out.println("2. Park Bike");
            System.out.println("3. Remove Vehicle");
            System.out.println("4. Display Vehicles");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            int choice = -1;

            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter vehicle number: ");
                    String carNumber = input.nextLine();

                    System.out.print("Enter owner name: ");
                    String carOwner = input.nextLine();

                    Car car = new Car(carNumber, carOwner);
                    manager.addVehicle(car);

                    break;

                case 2:

                    System.out.print("Enter vehicle number: ");
                    String bikeNumber = input.nextLine();

                    System.out.print("Enter owner name: ");
                    String bikeOwner = input.nextLine();

                    Bike bike = new Bike(bikeNumber, bikeOwner);
                    manager.addVehicle(bike);

                    break;

                case 3:

                    System.out.print("Enter vehicle number to remove: ");
                    String removeNumber = input.nextLine();

                    manager.removeVehicle(removeNumber);

                    break;

                case 4:

                    manager.displayVehicles();

                    break;

                case 5:

                    System.out.println("Thank you for using the system.");
                    input.close();
                    return;

                default:

                    System.out.println("Invalid choice!");
            }
        }
    }
}