import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Optional;

import payments.InsurancePolicy;
import filehandling.FileHandling;
import loaddata.LoadData;
import maintenance.MaintenanceRecord;
import users.Customer;
import users.Employee;
import vehicles.Vehicle;

public class EmployeeController {

    private Employee activeEmployee;

    @FXML private Label welcomeLabel;

    // primary VBoxes
    @FXML private VBox registerCustomerForm;
    @FXML private VBox rentVehicleForm;
    @FXML private VBox returnVehicleForm;
    @FXML private VBox searchCustomerForm;
    @FXML private VBox searchVehicleForm;
    @FXML private VBox availableVehiclesForm;
    @FXML private VBox serviceCenterForm;

    // sub VBoxes for service center
    @FXML private VBox addMaintenanceSubForm;
    @FXML private VBox viewMaintenanceSubForm;

    // customer registration
    @FXML private TextField custIdField;
    @FXML private TextField custNameField;

    // rent
    @FXML private ComboBox<String> rentVehicleCombo;
    @FXML private TextField rentCustIdField;
    @FXML private TextField rentDateField;
    @FXML private TextField rentDaysField;
    @FXML private ComboBox<String> insurancePackageComboBox;

    // return
    @FXML private ComboBox<String> returnVehicleCombo;
    @FXML private TextField returnCustIdField;

    // search & lists
    @FXML private TextField searchCustQueryField;
    @FXML private ListView<String> searchCustResultList;

    @FXML private TextField searchVehicleQueryField;
    @FXML private ListView<String> searchVehicleResultList;

    @FXML private ComboBox<String> branchSelectCombo;
    @FXML private ListView<String> availableVehiclesList;

    // serivice center inputs
    @FXML private TextField maintVehicleIdField;
    @FXML private TextField maintDateField;
    @FXML private TextField maintTypeField;
    @FXML private TextField viewMaintVehicleIdField;
    @FXML private ListView<String> maintenanceRecordsList;

    @FXML
    public void initialize() {
        if (insurancePackageComboBox != null) {
            // insurance
            insurancePackageComboBox.getItems().setAll("None", "Regular Insurance", "Premium Insurance");
            insurancePackageComboBox.getSelectionModel().select("None");
        }
        
        // bracnches
        if (branchSelectCombo != null) {
            branchSelectCombo.getItems().setAll("Cairo", "Giza", "Alexandria");
        }
    }

    // helper methods
    private double getInsuranceDiscountRate(String insuranceType) {
        if (insuranceType == null || insuranceType.equalsIgnoreCase("None")) {
            return InsurancePolicy.insurancePackage(false, "none");
        }

        if (insuranceType.equalsIgnoreCase("Regular Insurance")) {
            return InsurancePolicy.insurancePackage(true, "regular");
        } else if (insuranceType.equalsIgnoreCase("Premium Insurance")) {
            return InsurancePolicy.insurancePackage(true, "premium");
        }

        return 0.0;
    }

    public void setActiveEmployee(Employee employee) {
        this.activeEmployee = employee;
        if (welcomeLabel != null && activeEmployee != null) {
            welcomeLabel.setText("Active Employee: " + activeEmployee.getEmployeeName() + " (ID: " + activeEmployee.getEmployeeID() + ")");
        }
    }

    private void hideAllForms() {
        VBox[] forms = {
            registerCustomerForm, rentVehicleForm, returnVehicleForm,
            searchCustomerForm, searchVehicleForm, availableVehiclesForm, serviceCenterForm
        };
        for (VBox form : forms) {
            if (form != null) {
                form.setVisible(false);
                form.setManaged(false);
            }
        }
        hideServiceSubForms();
    }

    private void hideServiceSubForms() {
        if (addMaintenanceSubForm != null) {
            addMaintenanceSubForm.setVisible(false);
            addMaintenanceSubForm.setManaged(false);
        }
        if (viewMaintenanceSubForm != null) {
            viewMaintenanceSubForm.setVisible(false);
            viewMaintenanceSubForm.setManaged(false);
        }
    }

    // navigation buttonss

    @FXML
    private void handleShowRegisterCustomer(ActionEvent event) {
        hideAllForms();
        if (registerCustomerForm != null) {
            registerCustomerForm.setVisible(true);
            registerCustomerForm.setManaged(true);
        }
    }

    @FXML
    private void handleShowRentVehicle(ActionEvent event) {
        hideAllForms();
        populateRentableVehicles();
        if (rentVehicleForm != null) {
            rentVehicleForm.setVisible(true);
            rentVehicleForm.setManaged(true);
        }
    }

    @FXML
    private void handleShowReturnVehicle(ActionEvent event) {
        hideAllForms();
        populateReturnableVehicles();
        if (returnVehicleForm != null) {
            returnVehicleForm.setVisible(true);
            returnVehicleForm.setManaged(true);
        }
    }

    @FXML
    private void handleShowSearchCustomer(ActionEvent event) {
        hideAllForms();
        if (searchCustomerForm != null) {
            searchCustomerForm.setVisible(true);
            searchCustomerForm.setManaged(true);
        }
    }

    @FXML
    private void handleShowSearchVehicle(ActionEvent event) {
        hideAllForms();
        if (searchVehicleForm != null) {
            searchVehicleForm.setVisible(true);
            searchVehicleForm.setManaged(true);
        }
    }

    @FXML
    private void handleShowAvailableVehicles(ActionEvent event) {
        hideAllForms();
        if (availableVehiclesForm != null) {
            availableVehiclesForm.setVisible(true);
            availableVehiclesForm.setManaged(true);
        }
    }

    @FXML
    private void handleShowServiceCenter(ActionEvent event) {
        hideAllForms();
        if (serviceCenterForm != null) {
            serviceCenterForm.setVisible(true);
            serviceCenterForm.setManaged(true);
        }
    }

    @FXML
    private void handleShowAddMaintenanceSubForm(ActionEvent event) {
        hideServiceSubForms();
        if (addMaintenanceSubForm != null) {
            addMaintenanceSubForm.setVisible(true);
            addMaintenanceSubForm.setManaged(true);
        }
    }

    @FXML
    private void handleShowViewMaintenanceSubForm(ActionEvent event) {
        hideServiceSubForms();
        if (viewMaintenanceSubForm != null) {
            viewMaintenanceSubForm.setVisible(true);
            viewMaintenanceSubForm.setManaged(true);
        }
    }

    // submissions

    @FXML
    private void handleSubmitRegisterCustomer(ActionEvent event) {
        String idText = custIdField != null ? custIdField.getText().trim() : "";
        String nameText = custNameField != null ? custNameField.getText().trim() : "";

        if (idText.isEmpty() || nameText.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please provide both Customer Number and Name!");
            return;
        }

        try {
            int custId = Integer.parseInt(idText);
            Customer customer = new Customer(custId, nameText);
            
            if (activeEmployee != null) {
                activeEmployee.registerCustomer(customer);
            } else {
                FileHandling.addCustomerLF(customer);
                LoadData.customerList.add(customer);
            }

            showAlert(Alert.AlertType.INFORMATION, "Success", "Customer " + nameText + " registered successfully!");
            custIdField.clear();
            custNameField.clear();
            hideAllForms();

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Customer Number must be an integer!");
        }
    }

    @FXML
    private void handleSubmitRentVehicle(ActionEvent event) {
        String selectedVehicle = rentVehicleCombo != null ? rentVehicleCombo.getValue() : null;
        String custIdStr = rentCustIdField != null ? rentCustIdField.getText().trim() : "";
        String rentDateStr = rentDateField != null ? rentDateField.getText().trim() : "";
        String daysStr = rentDaysField != null ? rentDaysField.getText().trim() : "1";
        String selectedInsurance = insurancePackageComboBox != null ? insurancePackageComboBox.getValue() : "None";

        if (selectedVehicle == null || custIdStr.isEmpty() || rentDateStr.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please fill in all rental fields (Vehicle, Customer Number, and Date)!");
            return;
        }

        // confirm employee id
        TextInputDialog verifyDialog = new TextInputDialog();
        verifyDialog.setTitle("Rental Authorization");
        verifyDialog.setHeaderText("Employee Verification");
        verifyDialog.setContentText("Enter your Employee ID to confirm contract creation:");

        Optional<String> result = verifyDialog.showAndWait();
        if (!result.isPresent() || result.get().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Cancelled", "Rental cancelled.");
            return;
        }

        try {
            int empId = Integer.parseInt(result.get().trim());
            int custId = Integer.parseInt(custIdStr);
            int rentalDays = Integer.parseInt(daysStr);

            String vehicleId = selectedVehicle.split(" ")[0];
            Vehicle vehicle = findVehicleById(vehicleId);

            if (vehicle != null) {
                // base price calculation
                double basePrice = calculateVehicleFee(vehicle, rentalDays);
                
                // apply insurance discount
                double discountRate = getInsuranceDiscountRate(selectedInsurance);
                double totalPrice = basePrice * (1.0 - discountRate);

                if (activeEmployee != null) {
                    activeEmployee.rentVehicle(vehicle);
                } else {
                    vehicle.setAvailable(false);
                    FileHandling.rewriteVehicleFile(vehicle.getType());
                }

                // save contract
                saveRentalContractToFile(vehicle.getType().toLowerCase(), vehicleId, custId, empId, rentalDays, rentDateStr, discountRate, totalPrice);

                showAlert(Alert.AlertType.INFORMATION, "Rental Confirmed!",
                        "=== RENTAL CONTRACT ===\n" + "Vehicle License: " + vehicleId + "\n" + "Customer Number: " + custId + "\n" + "Rental Date: " + rentDateStr + "\n" + "Insurance Package: " + (selectedInsurance != null ? selectedInsurance : "None") + "\n" + "Processed by Employee ID: " + empId + "\n" +
                        "-----------------------------\n" + "TOTAL PRICE: $" + String.format("%.2f", totalPrice));

                hideAllForms();
            } else {
                showAlert(Alert.AlertType.ERROR, "Error", "Vehicle not found.");
            }

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "IDs and Days must be valid numbers!");
        }
    }

    private void saveRentalContractToFile(String type, String vehicleId, int custId, int empId, int days, String date, double discount, double totalPrice) {
        File file = new File("VehiclesFiles/RentalContract.txt");
        try (FileWriter fw = new FileWriter(file, true);
             PrintWriter pw = new PrintWriter(fw)) {
            // Output format: type,vehicleID,customerID,employeeID,days,date,discountRate,totalPrice
            pw.println(String.format("%s,%s,%d,%d,%d,%s,%.2f,%.1f", type, vehicleId, custId, empId, days, date, discount, totalPrice));
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "File Error", "Could not save rental contract to RentalContract.txt");
        }
    }

    @FXML
    private void handleSubmitReturnVehicle(ActionEvent event) {
        String selectedVehicle = returnVehicleCombo != null ? returnVehicleCombo.getValue() : null;
        String custIdStr = returnCustIdField != null ? returnCustIdField.getText().trim() : "";

        if (selectedVehicle == null || custIdStr.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Selection Error", "Please select a vehicle and enter Customer Number!");
            return;
        }

        try {
            int custId = Integer.parseInt(custIdStr);
            String vehicleId = selectedVehicle.split(" ")[0];
            Vehicle vehicle = findVehicleById(vehicleId);

            if (vehicle != null) {
                if (activeEmployee != null) {
                    activeEmployee.returnVehicle(vehicle);
                } else {
                    vehicle.setAvailable(true);
                    FileHandling.rewriteVehicleFile(vehicle.getType());
                }

                showAlert(Alert.AlertType.INFORMATION, "Success", 
                    "Vehicle " + vehicleId + " returned successfully by Customer #" + custId);
                hideAllForms();
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Customer Number must be a valid integer!");
        }
    }

    @FXML
    private void handleExecuteSearchCustomer(ActionEvent event) {
        String query = searchCustQueryField != null ? searchCustQueryField.getText().trim().toLowerCase() : "";
        ObservableList<String> results = FXCollections.observableArrayList();

        if (query.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter a name or number to search!");
            return;
        }

        for (Customer c : LoadData.customerList) {
            if (String.valueOf(c.getCustomerNumber()).contains(query) || c.getCustomerName().toLowerCase().contains(query)) {
                results.add("Customer Number: " + c.getCustomerNumber() + " | Name: " + c.getCustomerName());
            }
        }

        if (results.isEmpty()) {
            results.add("No customers found matching: " + query);
        }

        searchCustResultList.setItems(results);
    }

    @FXML
    private void handleExecuteSearchVehicle(ActionEvent event) {
        String query = searchVehicleQueryField != null ? searchVehicleQueryField.getText().trim().toLowerCase() : "";
        ObservableList<String> results = FXCollections.observableArrayList();

        if (query.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter a vehicle ID or type to search!");
            return;
        }

        for (Vehicle v : LoadData.allVehiclesList) {
            if (v.getVehicleID().toLowerCase().contains(query) || v.getType().toLowerCase().contains(query)) {
                String status = v.isAvailable() ? "Available" : "Rented";
                results.add("ID: " + v.getVehicleID() + " | Type: " + v.getType().toUpperCase() + " | Branch: " + v.getBranch() + " | Status: " + status);
            }
        }

        if (results.isEmpty()) {
            results.add("No vehicles found matching: " + query);
        }

        searchVehicleResultList.setItems(results);
    }

    @FXML
    private void handleSearchAvailableVehicles(ActionEvent event) {
        String selectedBranch = branchSelectCombo != null ? branchSelectCombo.getValue() : null;

        if (selectedBranch == null) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please select a branch!");
            return;
        }

        ObservableList<String> items = FXCollections.observableArrayList();
        String searchBranch = selectedBranch.toLowerCase();

        for (Vehicle v : LoadData.allVehiclesList) {
            if (v.isAvailable() && v.getBranch().equalsIgnoreCase(searchBranch)) {
                items.add("License: " + v.getVehicleID() + " | Type: " + v.getType().toUpperCase() + " | Branch: " + v.getBranch());
            }
        }

        if (items.isEmpty()) {
            items.add("No vehicles available in branch: " + selectedBranch);
        }

        availableVehiclesList.setItems(items);
    }

    @FXML
    private void handleSubmitMaintenanceRecord(ActionEvent event) {
        String vid = maintVehicleIdField != null ? maintVehicleIdField.getText().trim() : "";
        String mrdate = maintDateField != null ? maintDateField.getText().trim() : "";
        String mrtype = maintTypeField != null ? maintTypeField.getText().trim() : "";

        if (vid.isEmpty() || mrdate.isEmpty() || mrtype.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please fill in all maintenance fields!");
            return;
        }

        // id calculationns
        int maxId = 999;
        if (LoadData.maintenanceRecordList != null) {
            for (MaintenanceRecord r : LoadData.maintenanceRecordList) {
                if (r.getRecordID() > maxId) {
                    maxId = r.getRecordID();
                }
            }
        }
        int nextId = maxId + 1;

        MaintenanceRecord record = new MaintenanceRecord(nextId, vid, mrdate, mrtype);
        
        // filehandling
        FileHandling.addMaintenanceRecordLF(record); 
        
        // removing duplicates

        showAlert(Alert.AlertType.INFORMATION, "Success", "Maintenance Record #" + nextId + " Recorded for Vehicle " + vid);

        maintVehicleIdField.clear();
        maintDateField.clear();
        maintTypeField.clear();
        hideAllForms();
    }

    @FXML
    private void handleExecuteShowMaintenance(ActionEvent event) {
        String vvid = viewMaintVehicleIdField != null ? viewMaintVehicleIdField.getText().trim() : "";
        ObservableList<String> results = FXCollections.observableArrayList();

        if (vvid.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter a Vehicle License ID!");
            return;
        }

        for (MaintenanceRecord record : LoadData.maintenanceRecordList) {
            if (record.getVehicleID().trim().equalsIgnoreCase(vvid)) {
                results.add("Record ID: " + record.getRecordID() + " | Date: " + record.getMaintenanceDate() + " | Type: " + record.getMaintenanceType());
            }
        }

        if (results.isEmpty()) {
            results.add("No maintenance records found for Vehicle ID: " + vvid);
        }

        maintenanceRecordsList.setItems(results);
    }

    // additional helpers

    private double calculateVehicleFee(Vehicle v, int days) {
        if (v == null) return 0.0;
        return v.RentalPayment(days);
    }

    private void populateRentableVehicles() {
        ObservableList<String> list = FXCollections.observableArrayList();
        for (Vehicle v : LoadData.allVehiclesList) {
            if (v.isAvailable()) {
                list.add(v.getVehicleID() + " (" + v.getType().toUpperCase() + ")");
            }
        }
        if (rentVehicleCombo != null) rentVehicleCombo.setItems(list);
    }

    private void populateReturnableVehicles() {
        ObservableList<String> list = FXCollections.observableArrayList();
        for (Vehicle v : LoadData.allVehiclesList) {
            if (!v.isAvailable()) {
                list.add(v.getVehicleID() + " (" + v.getType().toUpperCase() + ")");
            }
        }
        if (returnVehicleCombo != null) returnVehicleCombo.setItems(list);
    }

    private Vehicle findVehicleById(String id) {
        for (Vehicle v : LoadData.allVehiclesList) {
            if (v.getVehicleID().equalsIgnoreCase(id.trim())) {
                return v;
            }
        }
        return null;
    }

    @FXML
    private void handleBackToMain(ActionEvent event) {
        try {
            File file = new File("main_view.fxml");
            Parent root = FXMLLoader.load(file.toURI().toURL());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}