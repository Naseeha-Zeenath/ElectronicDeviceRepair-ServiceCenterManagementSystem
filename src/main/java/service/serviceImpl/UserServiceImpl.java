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
        return null;
    }
}
