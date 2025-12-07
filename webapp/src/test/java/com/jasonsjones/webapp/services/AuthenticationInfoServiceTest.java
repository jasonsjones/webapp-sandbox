package com.jasonsjones.webapp.services;

import com.jasonsjones.webapp.entities.AuthenticationInfo;
import com.jasonsjones.webapp.repositories.AuthenticationInfoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.any;

public class AuthenticationInfoServiceTest {

    @Mock
    private AuthenticationInfoRepository authenticationInfoRepository;

    @InjectMocks
    private AuthenticationInfoService authenticationInfoService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testAddAuthInfoWithPassword() {
        // Given
        UUID userId = UUID.randomUUID();
        String password = "password";
        AuthenticationInfo authInfoToSave = new AuthenticationInfo(userId, password);

        when(authenticationInfoRepository.save(any(AuthenticationInfo.class))).thenReturn(authInfoToSave);

        // When
        AuthenticationInfo savedAuthInfo = authenticationInfoService.addAuthInfo(userId, password);

        // Then
        ArgumentCaptor<AuthenticationInfo> authInfoCaptor = ArgumentCaptor.forClass(AuthenticationInfo.class);
        verify(authenticationInfoRepository).save(authInfoCaptor.capture());

        AuthenticationInfo capturedAuthInfo = authInfoCaptor.getValue();
        assertEquals(userId, capturedAuthInfo.getUserId());

        assertEquals(authInfoToSave, savedAuthInfo);
    }

    @Test
    public void testAddAuthInfoWithNullPassword() {
        // Given
        UUID userId = UUID.randomUUID();
        String defaultPassword = "ChangeMe";
        AuthenticationInfo authInfoToSave = new AuthenticationInfo(userId, defaultPassword);

        when(authenticationInfoRepository.save(any(AuthenticationInfo.class))).thenReturn(authInfoToSave);

        // When
        AuthenticationInfo savedAuthInfo = authenticationInfoService.addAuthInfo(userId, null);

        // Then
        ArgumentCaptor<AuthenticationInfo> authInfoCaptor = ArgumentCaptor.forClass(AuthenticationInfo.class);
        verify(authenticationInfoRepository).save(authInfoCaptor.capture());

        AuthenticationInfo capturedAuthInfo = authInfoCaptor.getValue();
        assertEquals(userId, capturedAuthInfo.getUserId());

        assertEquals(authInfoToSave, savedAuthInfo);
    }
}
