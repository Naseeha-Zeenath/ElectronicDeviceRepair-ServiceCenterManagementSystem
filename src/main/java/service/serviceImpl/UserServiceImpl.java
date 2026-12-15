package service.serviceImpl;

import entity.User;

public interface UserServiceImpl {
    User findByUsername(String username);
}
