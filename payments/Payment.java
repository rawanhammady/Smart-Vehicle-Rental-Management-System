package payments;
import vehicles.*;

public class Payment {

    static double paymentclassbase;
    static double totalPaymentclass;

    public static double calculatePayment(Vehicle v, int days, double insurance) {
        switch(v.getType().trim().toLowerCase()) {
            case "car":
                paymentclassbase = (Car.carDailyRate)*days;
                break;
            case "truck":
                paymentclassbase = (Truck.truckDailyRate)*days;
                break;
            case "suv":
                paymentclassbase = (SUV.suvDailyRate)*days;
                break;
            case "ev":
                paymentclassbase = (EV.evDailyRate)*days;
                break;
            default:
                System.out.println("\nError making payment\n");
        }

        totalPaymentclass = (1-insurance) * paymentclassbase;
        return totalPaymentclass;
    }
}
