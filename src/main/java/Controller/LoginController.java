package Controller;

import Service.LoginService;
import Service.Impl.LoginServiceImpl;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.dto.Users;

import java.io.IOException;

public class LoginController {

    @FXML
    private Button btnLogin;

    @FXML
    private Button btnSingup;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtPassword;

    private final LoginService loginService;

    public LoginController() {
        this.loginService = new LoginServiceImpl();
    }

    @FXML
    void btnLoginOnAction(ActionEvent event) {
        String email = txtEmail.getText().trim();
        String password = txtPassword.getText();

        // Validation
        if (email.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Email and Password are required!");
            return;
        }

        // Email validation
        if (!loginService.isValidEmail(email)) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Email must end with @gmail.com");
            return;
        }

        // Authenticate user
        Users user = loginService.authenticate(email, password);

        if (user == null) {
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid email or password!");
            return;
        }

        // Successful login - navigate to dashboard
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/View/Dashboard.fxml"));
            Parent root = loader.load();

            // Get the controller and pass user data
            DashboardController dashboardController = loader.getController();
            dashboardController.setUserData(user);

            Stage stage = (Stage) btnLogin.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Dashboard");

            // Clear password field for security
            txtPassword.clear();

        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to load dashboard");
        }
    }

    @FXML
    void btnSingupOnAction(ActionEvent event) {
        try {
            Stage stage = (Stage) btnSingup.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/View/SingUp.fxml"));
            stage.setScene(new Scene(root));
            stage.setTitle("Sign Up Page");
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to load sign up page");
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}