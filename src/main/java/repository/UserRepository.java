package repository;

import entity.User;

public interface UserRepository {
    User findByUsername(String username);

}
