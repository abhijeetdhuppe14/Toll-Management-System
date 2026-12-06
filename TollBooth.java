package t1;

public class TollBooth {

    private Vehicle[] vehicles;
    private int vehicleCount;

    // Constructor
    public TollBooth(int size) {
        vehicles = new Vehicle[size];
        vehicleCount = 0;
    }

    // Add Vehicle
    public void addVehicle(Vehicle vehicle) {

        if (vehicleCount < vehicles.length) {

            vehicles[vehicleCount] = vehicle;
            vehicleCount++;

            System.out.println("Vehicle Added Successfully");
        }
        else {
            System.out.println("Toll Booth is Full");
        }
    }

    // Calculate Total Toll
    public void calculateTotalToll() {

        int total = 0;

        for (int i = 0; i < vehicleCount; i++) {
            total += vehicles[i].calculateToll();
        }

        System.out.println("Total Collection: Rs. " + total);
    }

    // Generate Report
    public void generateReport() {

        System.out.println("\n===== TOLL REPORT =====");

        for (int i = 0; i < vehicleCount; i++) {

            System.out.println(
                "Vehicle Type: " +
                vehicles[i].getClass().getSimpleName()
            );

            System.out.println(
                "Persons: " + vehicles[i].getPersons()
            );

            System.out.println(
                "Toll: Rs. " + vehicles[i].calculateToll()
            );

            System.out.println("--------------------------");
        }

        calculateTotalToll();
    }
}
    