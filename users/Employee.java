package users;
import filehandling.FileHandling;
import loaddata.LoadData;
import vehicles.*;

interface EmployeeInterface {
    public void registerCustomer(Customer customer);
    public void rentVehicle(Vehicle vehicle);
    public void returnVehicle(Vehicle vehicle);
    public void displayAvailableVehicles(String branch);
}

public class Employee implements EmployeeInterface {
    private int employeeID;
    private String employeeName;
    public static int employeeIDno = FileHandling.getLastEmployeeID();

    public Employee(String employeeName) {
        this.employeeID = ++employeeIDno;
        this.employeeName = employeeName;
    }

    public Employee(int employeeID, String employeeName) {
        
        this.employeeID = employeeID;
        this.employeeName = employeeName;
    }

    @Override
    public void registerCustomer(Customer customer) {
        FileHandling.addCustomerLF(customer);
        System.out.println("Customer added successfully");
    }

    @Override
    public void rentVehicle(Vehicle vehicle) {
        if (!vehicle.isAvailable()) {
            System.out.println("\nVehicle already rented\n");
            return;
        }
        vehicle.setAvailable(false);

        for (Vehicle v : LoadData.allVehiclesList) {
            if (v.getVehicleID().equalsIgnoreCase(vehicle.getVehicleID())) {
                v.setAvailable(false);
                break;
            }
        }

        FileHandling.rewriteVehicleFile(vehicle.getType());

        String type = vehicle.getType();
        switch (type.trim().toLowerCase()) {
            case "car":
                LoadData.carList = FileHandling.loadCarsFromFile();
                break;
            case "suv":
                LoadData.suvList = FileHandling.loadSUVsFromFile();
                break;
            case "ev":
                LoadData.evList = FileHandling.loadEVsFromFile();
                break;
            case "truck":
                LoadData.truckList = FileHandling.loadTrucksFromFile();
                break;
        } 
    }

    @Override
    public void returnVehicle(Vehicle vehicle) {
        if (vehicle.isAvailable()) {
            System.out.println("\nVehicle already returned\n");
            return;
        }
        vehicle.setAvailable(true);

        for (Vehicle v : LoadData.allVehiclesList) {
            if (v.getVehicleID().equalsIgnoreCase(vehicle.getVehicleID())) {
                v.setAvailable(true);
                break;
            }
        }

        FileHandling.rewriteVehicleFile(vehicle.getType());

        String type = vehicle.getType();
        switch (type.trim().toLowerCase()) {
            case "car":
                LoadData.carList = FileHandling.loadCarsFromFile();
                break;
            case "suv":
                LoadData.suvList = FileHandling.loadSUVsFromFile();
                break;
            case "ev":
                LoadData.evList = FileHandling.loadEVsFromFile();
                break;
            case "truck":
                LoadData.truckList = FileHandling.loadTrucksFromFile();
                break;
        } 
    }

    @Override
    public void displayAvailableVehicles(String branch) {
        if (FileHandling.showAvailableVehicles(branch).isEmpty()) {
            System.out.println("\nNo vehicles are currently available\n");
        } 
        else {
            System.out.println("\n" + FileHandling.showAvailableVehicles(branch).isEmpty() + "\n");
        }
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
}
