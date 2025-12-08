package com.jasonsjones.webapp.services;

import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jasonsjones.webapp.entities.AuthenticationInfo;
import com.jasonsjones.webapp.repositories.AuthenticationInfoRepository;

@Service
public class AuthenticationInfoService {
    private static final String DEFAULT_PASSWORD = "ChangeMe";

    private final PasswordEncoder passwordEncoder;
    private final AuthenticationInfoRepository authenticationInfoRepository;

    public AuthenticationInfoService(PasswordEncoder passwordEncoder, AuthenticationInfoRepository authenticationInfoRepository) {
        this.passwordEncoder = passwordEncoder;
        this.authenticationInfoRepository = authenticationInfoRepository;
    }

    public AuthenticationInfo addAuthInfo(UUID userId, String rawPassword) {
        String passwordToHash = rawPassword != null ? rawPassword : DEFAULT_PASSWORD;
        String hashedPassword = this.passwordEncoder.encode(passwordToHash);

        AuthenticationInfo authInfo = new AuthenticationInfo(userId, hashedPassword);
        return authenticationInfoRepository.save(authInfo);
    }

    public boolean verifyPassword(UUID userId, String rawPassword) {
        AuthenticationInfo authInfo = authenticationInfoRepository.findByUserId(userId);
        if (authInfo == null) {
            return false;
        }
        return passwordEncoder.matches(rawPassword, authInfo.getPasswordHash());
    }
}
