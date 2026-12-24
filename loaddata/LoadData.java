package loaddata;
import filehandling.*;
import java.util.ArrayList;
import maintenance.MaintenanceRecord;
import payments.RentalContract;
import users.Customer;
import users.Employee;
import vehicles.Car;
import vehicles.EV;
import vehicles.SUV;
import vehicles.Truck;
import vehicles.Vehicle;

public class LoadData {
    public static ArrayList<Customer> customerList = FileHandling.loadCustomersFromFile();
    public static ArrayList<Employee> employeeList = FileHandling.loadEmployeesFromFile();

    public static ArrayList<Vehicle> allVehiclesList = FileHandling.loadAllVehicles();
    
    public static ArrayList<Car> carList = FileHandling.loadCarsFromFile();
    public static ArrayList<SUV> suvList = FileHandling.loadSUVsFromFile();
    public static ArrayList<EV> evList = FileHandling.loadEVsFromFile();
    public static ArrayList<Truck> truckList = FileHandling.loadTrucksFromFile();

    public static ArrayList<RentalContract> rentalContractList = FileHandling.loadRentalContractsFromFile();

    public static ArrayList<MaintenanceRecord> maintenanceRecordList = FileHandling.loadMaintenanceRecordsFromFile();
}