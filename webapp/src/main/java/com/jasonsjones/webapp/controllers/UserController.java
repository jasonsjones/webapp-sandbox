package com.jasonsjones.webapp.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jasonsjones.webapp.services.UserService;
import com.jasonsjones.webapp.services.AuthenticationInfoService;
import com.jasonsjones.webapp.entities.User;
import com.jasonsjones.webapp.entities.dto.RegisterUserDto;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;
    private final AuthenticationInfoService authenticationInfoService;

    public UserController(UserService userService, AuthenticationInfoService authenticationInfoService) {
        this.userService = userService;
        this.authenticationInfoService = authenticationInfoService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public User registerNewUser(@RequestBody RegisterUserDto dto) {
        var newUser = this.userService.createUser(dto.getFirstName(), dto.getLastName(), dto.getEmail());
        this.authenticationInfoService.addAuthInfo(newUser.getId(), dto.getPassword());
        return newUser;
    }
    
    @GetMapping
    public List<User> getAllUsers() {
        return this.userService.getAllUsers();
    }

    @GetMapping("/{userId}")
    public User getUser(@PathVariable UUID userId) {
        return this.userService.getUserById(userId);
    }

    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable UUID userId) {
        this.userService.deleteUserById(userId);
    }
    
}
