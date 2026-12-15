package controller.Login;


import dto.LoginDTO;

public class LoginController {

    public void login(LoginDTO loginDTO) {

        System.out.println("Username: " + loginDTO.getUsername());
        System.out.println("Password :" + loginDTO.getPassword());

    }
}