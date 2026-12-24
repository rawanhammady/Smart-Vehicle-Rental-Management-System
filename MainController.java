import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

import loaddata.LoadData;
import users.Employee;

public class MainController {

    @FXML
    private void handleAdminClick(ActionEvent event) {
        // admin passweord
        TextInputDialog passwordDialog = new TextInputDialog();
        passwordDialog.setTitle("Admin Authentication");
        passwordDialog.setHeaderText("Admin Access Required");
        passwordDialog.setContentText("Enter Admin Password:");

        Optional<String> result = passwordDialog.showAndWait();

        // verify
        if (result.isPresent()) {
            String enteredPassword = result.get().trim();
            
            if (enteredPassword.equals("admin123")) {
                // correct, go to admin view
                try {
                    File file = new File("admin_view.fxml");
                    FXMLLoader loader = new FXMLLoader(file.toURI().toURL());
                    Parent root = loader.load();

                    Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                    stage.setScene(new Scene(root));
                    stage.show();
                } catch (IOException e) {
                    e.printStackTrace();
                    showAlert(Alert.AlertType.ERROR, "File Error", "Could not load admin_view.fxml");
                }
            } else {
                // wrong pass
                showAlert(Alert.AlertType.ERROR, "Access Denied", "Invalid admin password!");
            }
        }
    }

    @FXML
    private void handleEmployeeClick(ActionEvent event) {
        // employee login
        handleOpenEmployeeView(event);
    }

    @FXML
    private void handleExitClick(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    private void handleOpenEmployeeView(ActionEvent event) {
        // emp id
        TextInputDialog idDialog = new TextInputDialog();
        idDialog.setTitle("Employee Login");
        idDialog.setHeaderText("Employee Access");
        idDialog.setContentText("Enter Employee ID:");

        Optional<String> idResult = idDialog.showAndWait();
        if (!idResult.isPresent() || idResult.get().trim().isEmpty()) return;

        // emp name
        TextInputDialog nameDialog = new TextInputDialog();
        nameDialog.setTitle("Employee Login");
        nameDialog.setHeaderText("Employee Access");
        nameDialog.setContentText("Enter Employee Name:");

        Optional<String> nameResult = nameDialog.showAndWait();
        if (!nameResult.isPresent() || nameResult.get().trim().isEmpty()) return;

        try {
            int empId = Integer.parseInt(idResult.get().trim());
            String empName = nameResult.get().trim();

            Employee authenticatedEmp = null;

            // compare w/ list
            for (Employee emp : LoadData.employeeList) {
                if (emp.getEmployeeID() == empId && emp.getEmployeeName().toLowerCase().contains(empName.toLowerCase())) {
                    authenticatedEmp = emp;
                    break;
                }
            }

            if (authenticatedEmp != null) {
                // employee view
                File file = new File("employee_view.fxml");
                FXMLLoader loader = new FXMLLoader(file.toURI().toURL());
                Parent root = loader.load();

                EmployeeController controller = loader.getController();
                controller.setActiveEmployee(authenticatedEmp);

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.show();
            } else {
                showAlert(Alert.AlertType.ERROR, "Access Denied", "Invalid Employee ID or Name!");
            }

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Employee ID must be a valid integer!");
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "File Error", "Could not load employee_view.fxml");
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