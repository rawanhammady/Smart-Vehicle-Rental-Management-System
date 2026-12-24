package users;
import filehandling.*;
import vehicles.*;

interface AdminBluePrint {
    void addVehicle(String vehicleType, String vehicleID, String branch, boolean isAvailable);
    void addEmployee(String name);
}

public class Admin {

    void addemployee(String name) {
        Employee employee = new Employee(name);
        FileHandling.addEmployeeLF(employee);
    }

    void addVehicle(String vehicleType, String vehicleID, String branch, boolean isAvailable) {
        boolean vehicleExists = false;
        for (Vehicle vehicle : Vehicle.getVehicles()) {
            if (vehicle.getVehicleID().equals(vehicleID)) {
                vehicleExists = true;
                break;
            }
        }    
        
        Vehicle vehicle = new Vehicle(vehicleType, vehicleID, branch, isAvailable);

            switch(vehicleType.toLowerCase()) {
                case "car":
                    Car car = new Car(vehicleID, branch, isAvailable);
                    FileHandling.addCarLF(car);
                    break;
                case "truck":
                    Truck truck = new Truck(vehicleID, branch, isAvailable);
                    FileHandling.addTruckLF(truck);
                    break;
                case "suv":
                    SUV suv = new SUV(vehicleID, branch, isAvailable);
                    FileHandling.addSUVLF(suv);
                    break;
                case "ev":
                    EV ev = new EV(vehicleID, branch, isAvailable);
                    FileHandling.addEVLF(ev);
                    break;
                default:
                    System.out.println("Invalid vehicle type.");
            }
    }  


}