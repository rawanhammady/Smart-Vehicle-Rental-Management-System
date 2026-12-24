package vehicles;

public class Car extends Vehicle {
    public static int noCars;
    public static double carDailyRate = 50;

    public Car(String vehicleID, String branch, boolean isAvailable) {
        super("car", vehicleID, branch, isAvailable);
        noCars++;
    }

    public double RentalPayment(int days) {
        return carDailyRate * days;
    }
}