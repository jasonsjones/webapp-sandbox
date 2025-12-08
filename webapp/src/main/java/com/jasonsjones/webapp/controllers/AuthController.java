package com.jasonsjones.webapp.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jasonsjones.webapp.entities.User;
import com.jasonsjones.webapp.entities.dto.RegisterUserDto;
import com.jasonsjones.webapp.services.AuthenticationInfoService;
import com.jasonsjones.webapp.services.UserService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final UserService userService;
    private final AuthenticationInfoService authenticationInfoService;

    public AuthController(UserService userService, AuthenticationInfoService authenticationInfoService) {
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
}
