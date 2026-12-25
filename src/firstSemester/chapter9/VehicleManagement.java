package firstSemester.chapter9;

import java.util.ArrayList;
import java.util.Scanner;

public class VehicleManagement {
    static ArrayList<Vehicle> vehicles = new ArrayList<>();
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
         Vehicle motor = new Vehicle("123554885","toyota", 2026,5000);

        String menu = """
                Welcome to this program, enter 1-4
                
                1. Add a vehicle
                2. Display a list of vehicle details
                3. Delete a vehicle
                4. Quit
                """;
        int userChoice;

         do{
              System.out.println(menu);
              userChoice = scanner.nextInt();
              scanner.nextLine();

               switch (userChoice) {

                 case 1 -> addVehicle();

                 case 2 -> display();
                 case 3 -> deleteVehicle();
                 case 4 -> System.out.println("program ended.Thanks for using this program ");
                 default -> System.out.println("Invalid choice ");

               }

         }while(userChoice != 4);

    }

    public static void addVehicle() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter vehicle Registration Number");
        String regNO = scanner.nextLine();
        System.out.print("Enter vehicles manufacturer");
        String make = scanner.nextLine();
        System.out.print("Enter vehicle's yearOfManufacture");
        int yearOfManufacture = scanner.nextInt();
        System.out.print("Enter vehicles price");
        double value = scanner.nextDouble();
        scanner.nextLine();

        Vehicle vehicle = new Vehicle(regNO,make, yearOfManufacture,value);
        vehicles.add(vehicle);
    }

//    public static void display(Vehicle vehicle) {
//        for (int i = 0; i < vehicles.size(); i++) {
//            if (vehicle == vehicles.get(i)) {
//                System.out.println(vehicle.getRegNo());
//                System.out.println(vehicle.getMake());
//                System.out.println(vehicle.getYearOfManufacture());
//                System.out.println(vehicle.getValue());
//            }
//            else{
//                System.out.println("vehicle doesn't exist");
//            }
//
//        }
        public static void display() {
            if (vehicles.isEmpty()) {
                System.out.println("No vehicles currently in the system.\n");
                return;
            }

            System.out.println("--- Vehicle List ---");
            for (Vehicle v : vehicles) { // Enhanced for-loop to print everything in the list
                System.out.println("Reg: " + v.getRegNo() + " | Make: " + v.getMake() +
                        " | Year: " + v.getYearOfManufacture() + " | Value: £" + v.getValue());
            }
            System.out.println();
        }


//
//    public static void deleteVehicle(Vehicle vehicle){
//        for(int i = 0; i < vehicles.size(); i++) {
//            if (vehicle != vehicles.get(i)) {
//                System.out.println("vehicle doesn't exist");
//            }
//            else{
//                vehicles.remove(vehicle);
//            }
//        }
//    }

public static void deleteVehicle() {
        Scanner scanner = new Scanner(System.in);
    if (vehicles.isEmpty()) {
        System.out.println("No vehicles to delete.\n");
        return;
    }

    System.out.print("Enter the Registration Number of the vehicle to delete: ");
    String targetRegNo = scanner.nextLine();

    for (int i = 0; i < vehicles.size(); i++) {
        // Use .equals() to compare Strings, not ==
        if (vehicles.get(i).getRegNo().equals(targetRegNo)) {
            vehicles.remove(i);
            System.out.println("Vehicle deleted successfully!\n");
            return; // Exit the method once found and deleted
        }
    }
    System.out.println("Vehicle with Registration Number " + targetRegNo + " doesn't exist.\n");
}


}