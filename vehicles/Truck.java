package vehicles;

public class Truck extends Vehicle {
    public static double truckDailyRate = 80.0;
    public static int noTrucks;

    public Truck(String vehicleID, String branch, boolean isAvailable) {
        super("truck", vehicleID, branch, isAvailable);
        noTrucks++;
    }

    public double RentalPayment(int days) {
        return truckDailyRate * days;
    }
}