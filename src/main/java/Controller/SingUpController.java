package Controller;

import Service.SingUpService;
import Service.Impl.SingUpServiceImpl;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class SingUpController {

    @FXML
    private Button btnBackToLogin;

    @FXML
    private Button btnSingup;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtFristName;

    @FXML
    private TextField txtLastName;

    @FXML
    private TextField txtPassword;

    @FXML
    private TextField txtReEnterPassword;

    private final SingUpService singUpService;

    public SingUpController() {
        this.singUpService = new SingUpServiceImpl();
    }

    @FXML
    void btnBackToLoginOnAction(ActionEvent event) {
        try {
            Stage stage = (Stage) btnBackToLogin.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/View/Login.fxml"));
            stage.setScene(new Scene(root));
            stage.setTitle("Login Page");
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to load login page");
        }
    }

    @FXML
    void btnSingupOnAction(ActionEvent event) {
        String firstName = txtFristName.getText().trim();
        String lastName = txtLastName.getText().trim();
        String email = txtEmail.getText().trim();
        String password = txtPassword.getText();
        String reEnterPassword = txtReEnterPassword.getText();

        // Validation - Check if fields are empty
        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() ||
                password.isEmpty() || reEnterPassword.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "All fields are required!");
            return;
        }

        // Email validation
        if (!singUpService.isValidEmail(email)) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Email must end with @gmail.com");
            return;
        }

        // Check if email already exists
        if (singUpService.emailExists(email)) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Email already exists in the database!");
            return;
        }

        // Password complexity validation
        String passwordError = singUpService.getPasswordError(password);
        if (passwordError != null) {
            showAlert(Alert.AlertType.WARNING, "Password Validation Error", passwordError);
            return;
        }

        // Password matching validation
        if (!password.equals(reEnterPassword)) {
            showAlert(Alert.AlertType.WARNING, "Validation Error",
                    "Password and Re-enter Password must match!");
            return;
        }

        // Register user
        boolean success = singUpService.registerUser(firstName, lastName, email, password);

        if (success) {
            showAlert(Alert.AlertType.INFORMATION, "Success",
                    "Registration successful! You can now login.");

            // Clear fields
            clearFields();

            // Navigate to login page
            btnBackToLoginOnAction(event);
        } else {
            showAlert(Alert.AlertType.ERROR, "Error",
                    "Failed to register user. Please try again.");
        }
    }

    private void clearFields() {
        txtFristName.clear();
        txtLastName.clear();
        txtEmail.clear();
        txtPassword.clear();
        txtReEnterPassword.clear();
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}