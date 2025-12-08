package com.jasonsjones.webapp.controllers;

import com.jasonsjones.webapp.entities.User;
import com.jasonsjones.webapp.entities.dto.LoginDto;
import com.jasonsjones.webapp.entities.dto.RegisterUserDto;
import com.jasonsjones.webapp.services.AuthenticationInfoService;
import com.jasonsjones.webapp.services.UserService;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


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

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginDto loginDto, HttpSession session) {
        User user = userService.findUserByEmail(loginDto.getEmail());
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        if (authenticationInfoService.verifyPassword(user.getId(), loginDto.getPassword())) {
            AuthResponse authResponse = new AuthResponse("Login successful");
            session.setAttribute("user", user);
            return ResponseEntity.ok(authResponse);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}

class AuthResponse {
    private String message;

    public AuthResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
