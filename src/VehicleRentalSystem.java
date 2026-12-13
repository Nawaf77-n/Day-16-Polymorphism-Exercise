import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VehicleRentalSystem {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

//        Car car = new Car("Accent", 7);
//        Car car1 = new Car("Mazda", 4);
//
//        car.displayDetails();
//        car1.displayDetails();
//
//        Bike bike = new Bike("NNN", 3);
//        Bike bike1 = new Bike("EEE", 3);
//
//        bike.displayDetails();
//        bike1.displayDetails();
//
//        Truck truck = new Truck("Pickup truck", 3);
//        Truck truck1 = new Truck("Fire truck", 3);
//
//        truck.displayDetails();
//        truck1.displayDetails();


        List<Vehicle> rentedVehicles = new ArrayList<>();

        System.out.println("Vehicle Rental System");
        System.out.println("1- Rent a car");
        System.out.println("2- Rent a bike");
        System.out.println("3- Rent a truck");
        System.out.println("4- View rented vehicles");
        System.out.println("5- Exit");

        int choice;


        do {
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:

                    System.out.print("Enter Car Model: ");
                    String model = input.nextLine();

                    System.out.print("Enter Rental Days: ");
                    int days = input.nextInt();

                    Vehicle car_ = new Car(model, days);
                    rentedVehicles.add(car_);

                    System.out.println("\nRental Details:");
                    car_.displayDetails();
                    System.out.println("Rental Cost: $" + car_.calculateRetnal() );

                    break;

                case 2:
                    System.out.print("Enter Bike Brand: ");
                    String brand = input.nextLine();

                    System.out.print("Enter Rental Hours: ");
                    int hours = input.nextInt();

                    Vehicle bike_ = new Bike(brand, hours);
                    rentedVehicles.add(bike_);

                    System.out.println("\nRental Details:");
                    bike_.displayDetails();
                    System.out.println("Rental Cost: $" + bike_.calculateRetnal());

                    break;

                case 3:
                    System.out.print("Enter Truck Type: ");
                    String type = input.nextLine();

                    System.out.print("Enter Rental Weeks: ");
                    int weeks = input.nextInt();

                    Vehicle truck_ = new Truck(type, weeks);
                    rentedVehicles.add(truck_);

                    System.out.println("\nRental Details: ");
                    truck_.displayDetails();
                    System.out.println("Rental Cost: $" + truck_.calculateRetnal());

                    break;

                case 4:
                    System.out.println("\nRented Vehicles:");

                    if (rentedVehicles.isEmpty()) {
                        System.out.println("List is empty. No vehicles rented yet.");
                    } else {
                        for (Vehicle vehicle : rentedVehicles) {
                            vehicle.displayDetails();
                            System.out.println("Rental Cost: $" + vehicle.calculateRetnal());
                            System.out.println();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using Vehicle Rental System!");
                    break;

                default:
                    System.out.println("Wrong input. Try again!");

            }


        } while (choice != 5);
    }
}