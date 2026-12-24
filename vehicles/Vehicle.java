package vehicles;

import java.util.ArrayList;
import loaddata.*;

public class Vehicle {
    private String vehicleID;
    private String branch;
    private boolean isAvailable;
    private String type;
    public static int noVehicles;

    public Vehicle(String type, String vehicleID, String branch, boolean isAvailable) {
        this.vehicleID = vehicleID;
        this.branch = branch;
        this.isAvailable = isAvailable;
        this.type = type;
        noVehicles++;
    }

    public double RentalPayment(int days) {
        return 50 * days; // overridden by child classes
    }

    public static ArrayList<Vehicle> getVehicles() {
        return LoadData.allVehiclesList;
    }

    // Getters and setters  
    public String getVehicleID() {
        return vehicleID;
    }

    public void setVehicleID(String vehicleID) {
        this.vehicleID = vehicleID;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getType() {
        return this.type;
    }
}
