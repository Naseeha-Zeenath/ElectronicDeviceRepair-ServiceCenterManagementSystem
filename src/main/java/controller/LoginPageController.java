package controller;

import controller.Login.LoginController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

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

        loginController.login(txtUserName.getText(),txtPassword.getText());

    }

    @FXML
    void linkForgotPasswordOnAction(ActionEvent event) {

    }

}
