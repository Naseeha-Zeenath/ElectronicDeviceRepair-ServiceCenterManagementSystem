package service;

import dto.LoginDTO;
import entity.User;

public interface UserService {

    User login(LoginDTO loginDTO);

}