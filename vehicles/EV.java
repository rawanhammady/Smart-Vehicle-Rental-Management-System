package vehicles;

public class EV extends Vehicle {
    public static double evDailyRate = 60.0;
    public static int noEVs;

    public EV(String vehicleID, String branch, boolean isAvailable) {
        super("ev", vehicleID, branch, isAvailable);
        noEVs++;
    }

    public double RentalPayment(int days) {
        return evDailyRate * days;
    }
}