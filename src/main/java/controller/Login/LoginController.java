package controller.Login;


import dto.LoginDTO;
import entity.User;
import service.UserService;
import service.serviceImpl.UserServiceImpl;

public class LoginController {

    private final UserService userService = new UserServiceImpl();

    public User login(LoginDTO loginDTO) {
        User user = userService.login(loginDTO);

        if (user == null){
            System.out.println("Login fail");
            return null;
        }
        System.out.println("Welcome"+user.getUsername());
        return user;
    }
}