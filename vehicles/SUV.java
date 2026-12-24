package vehicles;

public class SUV extends Vehicle {
    public static double suvDailyRate = 70.0;
    public static int noSUVs;

    public SUV(String vehicleID, String branch, boolean isAvailable) {
        super("suv", vehicleID, branch, isAvailable);
        noSUVs++;
    }

    public double RentalPayment(int days) {
        return suvDailyRate * days;
    }
}