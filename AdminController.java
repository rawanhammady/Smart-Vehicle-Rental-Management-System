import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

import filehandling.FileHandling;
import users.Employee;
import vehicles.Car;
import vehicles.EV;
import vehicles.SUV;
import vehicles.Truck;

public class AdminController {

    // Vboxes
    @FXML private VBox addEmployeeForm;
    @FXML private VBox addVehicleForm;

    // input fields
    @FXML private TextField empNameField;
    @FXML private TextField vehicleIdField;
    @FXML private ComboBox<String> branchField;
    @FXML private ComboBox<String> vehicleTypeField;

    @FXML
    public void initialize() {
        if (vehicleTypeField != null) {
            vehicleTypeField.setItems(
                FXCollections.observableArrayList("Car", "EV", "SUV", "Truck")
            );
        }

        if (branchField != null) {
            branchField.setItems(
                FXCollections.observableArrayList("Cairo", "Giza", "Alexandria")
            );
        }

        hideAllForms();
    }

    private void hideAllForms() {
        if (addEmployeeForm != null) {
            addEmployeeForm.setVisible(false);
            addEmployeeForm.setManaged(false);
        }
        if (addVehicleForm != null) {
            addVehicleForm.setVisible(false);
            addVehicleForm.setManaged(false);
        }
    }

    // handlers

    @FXML
    private void handleShowEmployeeForm(ActionEvent event) {
        hideAllForms();
        if (addEmployeeForm != null) {
            addEmployeeForm.setVisible(true);
            addEmployeeForm.setManaged(true);
        }
    }

    @FXML
    private void handleShowVehicleForm(ActionEvent event) {
        hideAllForms();
        if (addVehicleForm != null) {
            addVehicleForm.setVisible(true);
            addVehicleForm.setManaged(true);
        }
    }

    // submissions handlers

    @FXML
    private void handleSubmitEmployee(ActionEvent event) {
        String empName = empNameField != null ? empNameField.getText().trim() : "";

        if (empName.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter an employee name!");
            return;
        }

        // automatically generate id
        int nextId = FileHandling.getLastEmployeeID() + 1;
        Employee newEmp = new Employee(nextId, empName);

        // Save via FileHandling
        FileHandling.addEmployeeLF(newEmp);

        showAlert(Alert.AlertType.INFORMATION, "Success", 
                "Employee '" + empName + "' added successfully with ID: " + nextId);

        if (empNameField != null) empNameField.clear();
        hideAllForms();
    }

    @FXML
    private void handleSubmitVehicle(ActionEvent event) {
        String vId = vehicleIdField != null ? vehicleIdField.getText().trim() : "";
        String selectedBranch = branchField != null ? branchField.getValue() : null;
        String type = vehicleTypeField != null ? vehicleTypeField.getValue() : null;

        if (vId.isEmpty() || selectedBranch == null || type == null) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please fill in all vehicle fields!");
            return;
        }

        // convert branch to lc before saving
        String branch = selectedBranch.toLowerCase();

        // add vehicle to correct file
        switch (type.toLowerCase()) {
            case "car":
                FileHandling.addCarLF(new Car(vId, branch, true));
                break;
            case "ev":
                FileHandling.addEVLF(new EV(vId, branch, true));
                break;
            case "suv":
                FileHandling.addSUVLF(new SUV(vId, branch, true));
                break;
            case "truck":
                FileHandling.addTruckLF(new Truck(vId, branch, true));
                break;
            default:
                showAlert(Alert.AlertType.ERROR, "Error", "Invalid vehicle type selected.");
                return;
        }

        showAlert(Alert.AlertType.INFORMATION, "Success", 
                type + " '" + vId + "' added to branch '" + branch + "' successfully!");

        if (vehicleIdField != null) vehicleIdField.clear();
        if (branchField != null) branchField.getSelectionModel().clearSelection();
        if (vehicleTypeField != null) vehicleTypeField.getSelectionModel().clearSelection();
        hideAllForms();
    }

    // additional handlers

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