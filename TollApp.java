package t1;

import java.util.Scanner;

public class TollApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TollBooth booth = new TollBooth(100);

        int choice;

        do {

            System.out.println("\n===== TOLL MANAGEMENT =====");
            System.out.println("1. Two Wheeler");
            System.out.println("2. Three Wheeler");
            System.out.println("3. Four Wheeler");
            System.out.println("4. Heavy Vehicle");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {

                System.out.print("Enter Number of Persons: ");
                int persons = sc.nextInt();

                if (persons <= 0) {
                    System.out.println("Invalid Person Count");
                    continue;
                }

                Vehicle vehicle = null;

                switch (choice) {

                    case 1:
                        vehicle = new TwoWheeler(persons);
                        break;

                    case 2:
                        vehicle = new ThreeWheeler(persons);
                        break;

                    case 3:
                        vehicle = new FourWheeler(persons);
                        break;

                    case 4:
                        vehicle = new HeavyVehicle(persons);
                        break;
                }

                booth.addVehicle(vehicle);

                System.out.println(
                    "Toll Amount: Rs. " +
                    vehicle.calculateToll()
                );
            }

            else if (choice == 5) {
                booth.generateReport();
            }

            else if (choice == 6) {
                System.out.println("Thank You!");
            }

            else {
                System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}

