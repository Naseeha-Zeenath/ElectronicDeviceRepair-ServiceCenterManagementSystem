package controller;

import controller.Login.LoginController;
import dto.LoginDTO;
import entity.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;

public class LoginPageController {

    private final LoginController loginController = new LoginController();

    @FXML
    private Button btnSignIn;

    @FXML
    private CheckBox chkRememberMe;

    @FXML
    private Hyperlink linkForgotPassword;

    @FXML
    private TextField txtUserName;

    @FXML
    private PasswordField txtPassword;

    @FXML
    void btnSignInOnAction(ActionEvent event) {

        if (txtUserName.getText().isEmpty()) {

            showAlert("Please enter your username!");

        } else if (txtPassword.getText().isEmpty()) {

            showAlert("Please enter your password!");

        } else {

            LoginDTO loginDTO = new LoginDTO();

            loginDTO.setUsername(txtUserName.getText());
            loginDTO.setPassword(txtPassword.getText());

            User user = loginController.login(loginDTO);


            if (user != null) {
                showAlert("Success");
            } else {
                showAlert("Invalid username or password!");
            }

        }

    }

    @FXML
    void linkForgotPasswordOnAction(ActionEvent event) {
//TODO
    }


    private void showAlert(String message) {

        Alert alert = new Alert(Alert.AlertType.WARNING);

        alert.setTitle("Login Validation");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

}
