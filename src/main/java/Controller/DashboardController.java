package Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import model.dto.Users;

import java.io.IOException;

public class DashboardController {

    @FXML
    private Button btnBackToLogin;

    @FXML
    private Label lblWelcome;

    private Users currentUser;


    public void setUserData(Users user) {
        this.currentUser = user;
        lblWelcome.setText("Welcome, " + user.getFirstName() + " " + user.getLastName() + "!");
    }

    @FXML
    void btnBackToLoginOnAction(ActionEvent event) {
        try {
            Stage stage = (Stage) btnBackToLogin.getScene().getWindow();
            Parent root = FXMLLoader.load(getClass().getResource("/View/Login.fxml"));
            stage.setScene(new Scene(root));
            stage.setTitle("Login Page");

            // Show logout confirmation
            showAlert(Alert.AlertType.INFORMATION, "Logged Out", "You have been successfully logged out.");

        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to return to login page");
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