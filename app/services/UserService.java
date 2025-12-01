package app.services;

import app.core.User;
import app.core.Person;
import app.core.repositories.UserRepository;

import java.util.ArrayList;
import java.util.List;

public class UserService {

    private UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User addUser(String name, String idNumber, int borrowLimit) {
        User user = new User(name, idNumber, borrowLimit);
        return repository.save(user);
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User findById(String idNumber) {
        return repository.findById(idNumber);
    }

    public boolean updateUser(String idNumber, String newName, String newIdNumber, int newBorrowLimit) {
        User updated = new User(newName, newIdNumber, newBorrowLimit);
        return repository.update(idNumber, updated);
    }

    public boolean removeUser(String idNumber) {
        return repository.delete(idNumber);
    }
}
