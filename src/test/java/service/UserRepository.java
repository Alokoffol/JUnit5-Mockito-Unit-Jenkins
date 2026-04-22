package service;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(int id);
    boolean existsById(int id);
    void deleteById(int id);
}