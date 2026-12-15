package service.serviceImpl;

import dto.LoginDTO;
import entity.User;
import repository.UserRepository;
import repository.repositoryImpl.UserRepositoryImpl;
import service.UserService;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository = new UserRepositoryImpl();

    @Override
    public User login(LoginDTO loginDTO) {
        User user = userRepository.findByUsername(loginDTO.getUsername());

        if (user == null) {
            System.out.println("Username not found!");
            return null;

        } else if (!user.getPassword().equals(loginDTO.getPassword())) {
            System.out.println("Incorrect password!");
            return null;

        } else {
            System.out.println("Login successful!");
            return user;
        }
    }
}
