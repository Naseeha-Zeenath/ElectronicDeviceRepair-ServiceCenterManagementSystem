package service.serviceImpl;

import entity.User;
import repository.UserRepository;
import repository.repositoryImpl.UserRepositoryImpl;
import service.UserService;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository = new UserRepositoryImpl();

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
