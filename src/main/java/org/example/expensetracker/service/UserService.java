package org.example.expensetracker.service;

import org.example.expensetracker.entity.User;
import org.example.expensetracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User saveUser(User user) {
        return repository.save(user);
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }
    public String login(String email, String password) {

        User user = repository.findByEmail(email);

        if(user != null && user.getPassword().equals(password)) {
            return "Login Successful";
        }

        return "Invalid Email or Password";
    }
}