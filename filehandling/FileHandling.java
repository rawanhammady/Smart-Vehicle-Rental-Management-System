package filehandling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import loaddata.LoadData;
import maintenance.MaintenanceRecord;
import payments.RentalContract;
import users.Customer;
import users.Employee;
import vehicles.Car;
import vehicles.EV;
import vehicles.SUV;
import vehicles.Truck;
import vehicles.Vehicle;

public class FileHandling {

    public static int getLastEmployeeID() {
        String lastLine = "";

        try (BufferedReader reader = new BufferedReader(new FileReader("UsersFiles/Employees.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lastLine = line; // updating until it holds the last non empty line
                }
            }

            if (!lastLine.isEmpty()) {
                String[] data = lastLine.split(",");
                return Integer.parseInt(data[0].trim()); // First element is the ID
            }
        } catch (Exception e) {
            System.out.println("Error reading Employees file.");
        }

        return 5000;
    }

    public static int getLastMaintenanceRecordID() {
        String lastLine = "";

        try (BufferedReader reader = new BufferedReader(new FileReader("VehiclesFiles/Maintenance.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lastLine = line; // update until holding the last non-empty line
                }
            }

            if (!lastLine.isEmpty()) {
                String[] data = lastLine.split(",");
                return Integer.parseInt(data[0].trim()); // first element is the Record ID
            }
        } catch (Exception e) {
            System.out.println("Error reading Maintenance file.");
        }

        // default starting ID
        return 1000;
    }

    public static ArrayList<Customer> loadCustomersFromFile() {
        ArrayList<Customer> tempList = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("UsersFiles/Customers.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue; // skip empty lines
                String[] data = line.split(",");
                int customerNumber = Integer.parseInt(data[0].trim());
                String customerName = data[1].trim();
                Customer customer = new Customer(customerNumber, customerName);
                tempList.add(customer);
            }
            reader.close();
            }
        catch (Exception e) {
            System.out.println("Error Customer reading file.");
        }

        return tempList;
    }

    public static ArrayList<Employee> loadEmployeesFromFile() {
        ArrayList<Employee> tempList = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("UsersFiles/Employees.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                int employeeID = Integer.parseInt(data[0].trim());
                String employeeName = data[1].trim();
                Employee employee = new Employee(employeeID, employeeName);
                tempList.add(employee);
            }
            reader.close();
            }
        catch (Exception e) {
            System.out.println("\nError Employee reading file\n");
        }

        return tempList;
    }

    public static ArrayList<MaintenanceRecord> loadMaintenanceRecordsFromFile() {
        ArrayList<MaintenanceRecord> tempList = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("VehiclesFiles/Maintenance.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                int recordID = Integer.parseInt(data[0].trim());
                String vehicleID = data[1].trim();
                String maintenanceDate = data[2].trim();
                String maintenanceType = data[3].trim();
                MaintenanceRecord record = new MaintenanceRecord(recordID, vehicleID, maintenanceDate, maintenanceType);
                tempList.add(record);
            }
            reader.close();
            }
        catch (Exception e) {
            System.out.println("\nError reading Maintenance Record file\n");
        }

        return tempList;
    }

    public static ArrayList<Car> loadCarsFromFile() {
        ArrayList<Car> tempList = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("VehiclesFiles/Cars.txt"));
            String line;
            String vehicleID = "";
            String branch = "";
            boolean isAvailable = false;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                vehicleID = data[0].trim().toLowerCase();
                branch = data[1].trim().toLowerCase();
                isAvailable = Boolean.parseBoolean(data[2].trim());

                Car car = new Car(vehicleID, branch, isAvailable);

                Vehicle vehicle = new Vehicle("car", vehicleID, branch, isAvailable);

                tempList.add(car);
            }
            reader.close();
        }
        catch (Throwable e) {
            System.out.println("\nError reading Cars file\n");
        }
        return tempList;
    }

    public static ArrayList<SUV> loadSUVsFromFile() {
        ArrayList<SUV> tempList = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("VehiclesFiles/SUVs.txt"));
            String line;
            String vehicleID = "";
            String branch = "";
            boolean isAvailable = false;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                vehicleID = data[0].trim().toLowerCase();
                branch = data[1].trim().toLowerCase();
                isAvailable = Boolean.parseBoolean(data[2].trim());

                SUV suv = new SUV(vehicleID, branch, isAvailable);

                Vehicle vehicle = new Vehicle("suv", vehicleID, branch, isAvailable);

                tempList.add(suv);
            }
            reader.close();
        }
        catch (Throwable e) {
            System.out.println("\nError reading SUV file\n");
        }
        return tempList;
    }

    public static ArrayList<EV> loadEVsFromFile() {
        ArrayList<EV> tempList = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("VehiclesFiles/EVs.txt"));
            String line;
            String vehicleID = "";
            String branch = "";
            boolean isAvailable = false;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");
                vehicleID = data[0].trim().toLowerCase();
                branch = data[1].trim().toLowerCase();
                isAvailable = Boolean.parseBoolean(data[2].trim());

                EV ev = new EV(vehicleID, branch, isAvailable);

                Vehicle vehicle = new Vehicle("ev", vehicleID, branch, isAvailable);

                tempList.add(ev);
            }
            reader.close();
        }
        catch (Throwable e) {
            System.out.println("\nError reading EV file\n");
        }
        return tempList;
    }

    public static ArrayList<Truck> loadTrucksFromFile() {
        ArrayList<Truck> tempList = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader("VehiclesFiles/Trucks.txt"));
            String line;
            String vehicleID = "";
            String branch = "";
            boolean isAvailable = false;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");
                vehicleID = data[0].trim().toLowerCase();
                branch = data[1].trim().toLowerCase();
                isAvailable = Boolean.parseBoolean(data[2].trim());

                Truck truck = new Truck(vehicleID, branch, isAvailable);

                Vehicle vehicle = new Vehicle("truck", vehicleID, branch, isAvailable);

                tempList.add(truck);
            }
            reader.close();
        }
        catch (Throwable e) {
            System.out.println("\nError reading Truck file\n");
        }
        return tempList;
    }

    public static ArrayList<Vehicle> loadAllVehicles() {
    ArrayList<Vehicle> tempList = new ArrayList<>();
    String[] filenameVehicles = {"VehiclesFiles/Cars.txt", "VehiclesFiles/EVs.txt", "VehiclesFiles/SUVs.txt", "VehiclesFiles/Trucks.txt"};

        for (String filename : filenameVehicles) {
            // determine vehicle type based on filename
            String vehicleType = "";
            switch (filename) {
                case "VehiclesFiles/Cars.txt":
                    vehicleType = "car";
                    break;
                case "VehiclesFiles/EVs.txt":
                    vehicleType = "ev";
                    break;
                case "VehiclesFiles/SUVs.txt":
                    vehicleType = "suv";
                    break;
                case "VehiclesFiles/Trucks.txt":
                    vehicleType = "truck";
                    break;
            }

            // 2. Read the file for this vehicle type
            try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;

                    String[] data = line.split(",");
                    String vehicleID = data[0].trim();
                    String branch = data[1].trim();
                    boolean isAvailable = Boolean.parseBoolean(data[2].trim());

                    // Create Vehicle object and add to list
                    Vehicle vehicle = new Vehicle(vehicleType, vehicleID, branch, isAvailable);
                    tempList.add(vehicle);
                }
            } 
            catch (Exception e) {
                System.out.println("\nError reading Vehicles files\n");
            }
        }

        return tempList;
    }

    public static ArrayList<RentalContract> loadRentalContractsFromFile() {
        ArrayList<RentalContract> tempList = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader("UsersFiles/RentalContract.txt"));
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");

                String vehicleType = data[0].trim();
                String vehicleID = data[1].trim();
                int custNum = Integer.parseInt(data[2].trim());
                int empID = Integer.parseInt(data[3].trim());
                int days = Integer.parseInt(data[4].trim());
                String contractDate = data[5].trim();
                double insurance = Double.parseDouble(data[6].trim());
                double payment = Double.parseDouble(data[7].trim());

                // Use your existing helper methods to get the actual objects!
                Vehicle vehicle = getVehicle(vehicleType, vehicleID);
                Customer customer = getCustomer(custNum);
                Employee employee = getEmployee(empID);

                // Create and add the contract if all objects were found
                if (vehicle != null && customer != null && employee != null) {
                    RentalContract contract = new RentalContract(vehicle, customer, employee, days, contractDate, insurance, payment);
                    tempList.add(contract);
                }
            }
        } 
        catch (Throwable e) {
            // System.out.println("\nError reading Rental Contract file\n");
        }

        return tempList;
    }


    public static boolean verifyOrFindUser(String userName, int userNum, String userType) {
        String fileName = "";
        // determine the file based on the user type
        if (userType.toLowerCase().equals("employee")) { 
            fileName = "UsersFiles/Employees.txt";
        }
        else if (userType.toLowerCase().equals("customer")) {
            fileName = "UsersFiles/Customers.txt";
        }
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));

            String line;

            while ((line = reader.readLine()) != null) { // loop through file liny by line
                String[] data = line.split(","); // split each line by commas, store in array data

                String nameFromFile = data[1].trim().toLowerCase(); // get name, remove whitespace, convert to lowercase
                int numFromFile = Integer.parseInt(data[0].trim()); // get ID, remove whitespace, convert to int (as its read as str)

                if ((nameFromFile.equals(userName.trim().toLowerCase())) && (numFromFile == userNum)) { // compare name and ID
                    reader.close(); // close file and close loop
                    return true; // user found
                }
            }
            reader.close(); // close file after loop ends
        }

        catch (Throwable e) {
            System.out.println("\nError reading User files\n");
            return false;
        }

        return false; // user not found
    }

    public static boolean searchVehicleLF(String licenseID) {
        String cleanID = licenseID.trim().toLowerCase();

        for (Vehicle v : LoadData.allVehiclesList) {
            if (v.getVehicleID().trim().toLowerCase().equals(cleanID)) {
                return true;
            }
        }
        return false;
    }

public static String showAvailableVehicles(String branch) {
    String vtype;

    String vehiclesList = "";
    String targetBranch = branch.trim().toLowerCase();
    String[] vehicleFiles = {
        "VehiclesFiles/Cars.txt", 
        "VehiclesFiles/EVs.txt", 
        "VehiclesFiles/SUVs.txt", 
        "VehiclesFiles/Trucks.txt"
    };

    for (String vehicleFile : vehicleFiles) {
        try (BufferedReader reader = new BufferedReader(new FileReader(vehicleFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                switch (vehicleFile) {
                    case "VehiclesFiles/Cars.txt":
                        vtype = "car";
                        break;
                    case "VehiclesFiles/EVs.txt":
                        vtype = "ev";
                        break;
                    case "VehiclesFiles/SUVs.txt":
                        vtype = "suv";
                        break;
                    case "VehiclesFiles/Trucks.txt":
                        vtype = "truck";
                        break;
                    default: {vtype = "";}
                }

                String[] data = line.split(",");
                if (data.length >= 3) {
                    String vehicleID = data[0].trim();
                    String vehicleBranch = data[1].trim().toLowerCase();
                    boolean isAvailable = Boolean.parseBoolean(data[2].trim());

                    // If branch matches, include it with its exact true/false status from file
                    if (vehicleBranch.equals(targetBranch)) {
                        vehiclesList += "ID: " + vehicleID + "Type: " +  vtype + " | Branch: " + data[1].trim() + " | Available: " + isAvailable + "\n";
                    }
                }
            }
        } catch (Throwable e) {
            System.out.println("\nError reading Vehicles files\n");
        }
    }

    if (vehiclesList.isEmpty()) {
        return "\nNo vehicles found for the selected branch\n";
    } else {
        return vehiclesList;
    }
}

    public static void addCarLF(Car car) {
        LoadData.carList.add(car);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("VehiclesFiles/Cars.txt", true))) {
            String line = car.getVehicleID() + "," + car.getBranch() + "," + car.isAvailable();
            writer.write(line);
            writer.newLine();
        } catch (Throwable e) {
            System.out.println("\nError writing car to file\n");
        }
    }

    public static void addEVLF(EV ev) {
        LoadData.evList.add(ev);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("VehiclesFiles/EVs.txt", true))) {
            String line = ev.getVehicleID() + "," + ev.getBranch() + "," + ev.isAvailable();
            writer.write(line);
            writer.newLine();
        } catch (Throwable e) {
            System.out.println("\nError writing EV to file\n");
        }
    }

    public static void addSUVLF(SUV suv) {
        LoadData.suvList.add(suv);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("VehiclesFiles/SUVs.txt", true))) {
            String line = suv.getVehicleID() + "," + suv.getBranch() + "," + suv.isAvailable();
            writer.write(line);
            writer.newLine();
        } catch (Throwable e) {
            System.out.println("\nError writing SUV to file\n");
        }
    }

    public static void addTruckLF(Truck truck) {
        LoadData.truckList.add(truck);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("VehiclesFiles/Trucks.txt", true))) {
            String line = truck.getVehicleID() + "," + truck.getBranch() + "," + truck.isAvailable();
            writer.write(line);
            writer.newLine();
        } catch (Throwable e) {
            System.out.println("\nError writing truck to file\n");
        }
    }

    public static void addToAllVehiclesLF(Vehicle vehicle) {
        LoadData.allVehiclesList.add(vehicle);
    }

    public static void addMaintenanceRecordLF(MaintenanceRecord mr) {
        LoadData.maintenanceRecordList.add(mr);

        // append the new record text file
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("VehiclesFiles/Maintenance.txt", true));
            String line = mr.getRecordID() + "," + mr.getVehicleID() + "," + mr.getMaintenanceDate() + "," + mr.getMaintenanceType();
            writer.newLine(); // Move to a new line before writing
            writer.write(line);
            writer.close();
        } 
        catch (Throwable e) {
            System.out.println("\nError writing to file\n");
        }
    }

    public static void addCustomerLF(Customer customer) {

        for (Customer existingCustomer : LoadData.customerList) {
        if (existingCustomer.getCustomerNumber() == customer.getCustomerNumber()) {
            System.out.println("\nError: Customer with phone number " + customer.getCustomerName() + " already exists\n");
            return; // exit, do not add to the list
            }
        }

        LoadData.customerList.add(customer);

        // append the new customer data file
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("UsersFiles/Customers.txt", true));
            String line = customer.getCustomerNumber() + "," + customer.getCustomerName();
            writer.newLine(); // Move to a new line before writing
            writer.write(line);
            writer.close();
        } 
        catch (Throwable e) {
            System.out.println("\nError writing to file\n");
        }
    }

    public static void addEmployeeLF(Employee employee) {
        LoadData.employeeList.add(employee);

        // append the new customer data file
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("UsersFiles/Employees.txt", true));
            String line = employee.getEmployeeID() + "," + employee.getEmployeeName();
            writer.newLine(); // Move to a new line before writing
            writer.write(line);
            writer.close();
        } 
        catch (Throwable e) {
            System.out.println("\nError writing to file\n");
        }
    }

    public static void addRentalContractLF(RentalContract contract) {
        if (contract == null) {
            System.out.println("\nError: Rental contract is null\n");
            return;
        }

        // 1. Append the contract line to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("VehiclesFiles/RentalContract.txt", true))) {
            String line = contract.getVType() + "," +
                        contract.getVID() + "," + 
                        contract.getCustNum() + "," + 
                        contract.getEmpID() + "," + 
                        contract.getNoDays() + "," + 
                        contract.getContractDate() + "," + 
                        contract.getInsuranceType() + "," + 
                        contract.getPaymentRC();

            writer.write(line);
            writer.newLine();
            writer.close();
        } catch (Throwable e) {
            System.out.println("\nError writing rental contract to file\n");
            return;
        }

        if (LoadData.rentalContractList != null) {
            LoadData.rentalContractList.add(contract);
        }
    }

    public static void rewriteVehicleFile(String vehicleType) {
        String filePath;
        switch (vehicleType.trim().toLowerCase()) {
            case "car":   filePath = "VehiclesFiles/Cars.txt"; break;
            case "ev":    filePath = "VehiclesFiles/EVs.txt"; break;
            case "suv":   filePath = "VehiclesFiles/SUVs.txt"; break;
            case "truck": filePath = "VehiclesFiles/Trucks.txt"; break;
            default:
                System.out.println("\nInvalid vehicle type\n");
                return;
        }

        // false overwrites the file cleanly without appending duplicate lines
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
            for (Vehicle v : LoadData.allVehiclesList) {
                if (v.getType().equalsIgnoreCase(vehicleType.trim())) {
                    // Simplified format: ID,branch,isAvailable
                    String line = v.getVehicleID() + "," + v.getBranch() + "," + v.isAvailable();
                    writer.write(line);
                    writer.newLine();
                }
            }
            writer.flush(); // Ensures updates hit the disk immediately
            writer.close();
        } 
        catch (Throwable e) {
            System.out.println("\nError rewriting vehicle file\n");
        }
    }

    public static Vehicle getVehicle(String type, String id) {
        try {
            switch (type.trim().toLowerCase()) {
                case "car":
                    for (Vehicle v: LoadData.carList) {
                        if (v.getVehicleID().equals(type));
                        return v;
                    }
                    break;
                case "ev":
                    for (Vehicle v: LoadData.evList) {
                        if (v.getVehicleID().equals(type)) {
                        return v; 
                        }
                    }
                    break;
                case "suv":
                    for (Vehicle v: LoadData.suvList) {
                        if (v.getVehicleID().equals(type));
                        return v;
                    }
                    break;
                case "truck":
                    for (Vehicle v: LoadData.truckList) {
                        if (v.getVehicleID().equals(type));
                        return v;
                    }
                    break;
                default: 
                System.out.println("\nVehicle not found\n");
                }
        }
        catch (Throwable e) {
            System.out.println("\nError\n");
        }
        return null;
    }

    public static Customer getCustomer(int custNum) {
        try {
            for (Customer c: LoadData.customerList) {
                if (c.getCustomerNumber() == custNum) {
                    return c;
                }
            }
        } catch (Throwable e) {
            System.out.println("\nError\n");
        }
        return null;
    }

    public static Employee getEmployee(int empID) {
        try {
            for (Employee emp: LoadData.employeeList) {
                if (emp.getEmployeeID() == empID) {
                    return emp;
                }
            }
        } catch (Throwable e) {
            System.out.println("\nError\n");
        }
        return null;
    }

    public static RentalContract getRentalContract(int contractID) {
        try {
            for (RentalContract contract : LoadData.rentalContractList) { // Or whatever your list name is in LoadData
                if (contract.getContractID() == contractID) {
                    return contract;
                }
            }
        } catch (Throwable e) {
            System.out.println("\nError\n");
        }
        return null;
    }
}