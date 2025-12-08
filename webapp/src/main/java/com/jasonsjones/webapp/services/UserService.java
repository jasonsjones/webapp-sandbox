package com.jasonsjones.webapp.services;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.jasonsjones.webapp.entities.User;
import com.jasonsjones.webapp.repositories.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String firstName, String lastName, String email) {
        User user = new User(firstName, lastName, email);
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(UUID id) {
        return userRepository.findById(id).orElse(null);
    }

    public void deleteUserById(UUID id) {
        userRepository.deleteById(id);
    }

    public User findUserByEmail(String email) {
        return userRepository.findUserByEmail(email);
    }

    public long getUserCount() {
        return userRepository.count();
    }
}
