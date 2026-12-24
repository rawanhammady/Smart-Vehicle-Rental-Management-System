package maintenance;
import filehandling.FileHandling;
import loaddata.LoadData;

abstract class MaintenanceRecordBluePrint {
    private int recordID;
    private String vehicleID;
    private String maintenanceDate;
    private String maintenanceType;

    abstract public String getVehicleID();
    abstract public int getRecordID();
    abstract public String getMaintenanceDate();
    abstract public String getMaintenanceType();
}

public class MaintenanceRecord extends MaintenanceRecordBluePrint {
    private int recordID;
    private String vehicleID;
    private String maintenanceDate;
    private String maintenanceType;
    public static int noMaintenanceID = FileHandling.getLastMaintenanceRecordID();

    public MaintenanceRecord(String vehicleID, String maintenanceDate, String maintenanceType) {
        this.recordID = noMaintenanceID++;
        this.vehicleID = vehicleID;
        this.maintenanceDate = maintenanceDate;
        this.maintenanceType = maintenanceType;
    }

    public MaintenanceRecord(int recordID, String vehicleID, String maintenanceDate, String maintenanceType) {
        this.recordID = recordID;
        this.vehicleID = vehicleID;
        this.maintenanceDate = maintenanceDate;
        this.maintenanceType = maintenanceType;
    }

    public String getVehicleID() {
        return this.vehicleID;
    }
    public int getRecordID() {
        return this.recordID;
    }
    public String getMaintenanceDate() {
        return this.maintenanceDate;
    }
    public String getMaintenanceType() {
        return this.maintenanceType;
    }

    public static void showMaintenanceRecord(String vehicleID) {
        boolean foundAny = false;

        for (MaintenanceRecord record : LoadData.maintenanceRecordList) {
            if (record.getVehicleID().trim().equalsIgnoreCase(vehicleID.trim())) {
                System.out.println("Record ID: " + record.getRecordID() + " | Date: " + record.getMaintenanceDate() + " | Type: " + record.getMaintenanceType());
                foundAny = true;
            }
        }

        if (!foundAny) {
            System.out.println("No maintenance records found for Vehicle ID: " + vehicleID);
        }
    }
}