package com.jasonsjones.webapp.services;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.jasonsjones.webapp.entities.AuthenticationInfo;
import com.jasonsjones.webapp.repositories.AuthenticationInfoRepository;

@Service
public class AuthenticationInfoService {
    private static final String DEFAULT_PASSWORD = "ChangeMe";

    private final AuthenticationInfoRepository authenticationInfoRepository;

    public AuthenticationInfoService(AuthenticationInfoRepository authenticationInfoRepository) {
        this.authenticationInfoRepository = authenticationInfoRepository;
    }

    public AuthenticationInfo addAuthInfo(UUID userId, String rawPassword) {
        String password = rawPassword != null ? rawPassword : DEFAULT_PASSWORD;
        AuthenticationInfo authInfo = new AuthenticationInfo(userId, password);
        return authenticationInfoRepository.save(authInfo);
    }
}
