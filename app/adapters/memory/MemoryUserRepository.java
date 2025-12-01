package app.adapters.memory;

import app.core.User;
import app.core.repositories.UserRepository;

import java.util.ArrayList;
import java.util.List;

public class MemoryUserRepository implements UserRepository {

    private List<User> users = new ArrayList<>();

    @Override
    public User save(User user) {
        users.add(user);
        return user;
    }

    @Override
    public User findById(String idNumber) {
        for (User u : users) {
            if (u.getIdNumber().equals(idNumber)) return u;
        }
        return null;
    }

    @Override
    public List<User> findAll() {
        return users;
    }

    @Override
    public boolean delete(String idNumber) {
        User user = findById(idNumber);
        if (user != null) {
            users.remove(user);
            return true;
        }
        return false;
    }

    @Override
    public boolean update(String idNumber, User updatedUser) {
        User existing = findById(idNumber);
        if (existing != null) {
            existing.setName(updatedUser.getName());
            existing.setIdNumber(updatedUser.getIdNumber());
            existing.setBorrowLimit(updatedUser.getBorrowLimit());
            return true;
        }
        return false;
    }
}
