package app.core.repositories;

import app.core.User;
import java.util.List;

public interface UserRepository {
    User save(User user);
    User findById(String idNumber);
    List<User> findAll();
    boolean delete(String idNumber);
    boolean update(String idNumber, User updatedUser);
}
