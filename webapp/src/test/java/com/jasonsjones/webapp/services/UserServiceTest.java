package com.jasonsjones.webapp.services;

import com.jasonsjones.webapp.entities.User;
import com.jasonsjones.webapp.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateUser() {
        // Given
        String firstName = "Jason";
        String lastName = "Jones";
        String email = "jason.jones@test.com";

        User userToSave = new User(firstName, lastName, email);

        when(userRepository.save(any())).thenReturn(userToSave);

        // When
        User savedUser = userService.createUser(firstName, lastName, email);

        // Then
        assertEquals(firstName, savedUser.getFirstName());
        assertEquals(lastName, savedUser.getLastName());
        assertEquals(email, savedUser.getEmail());
    }

    @Test
    public void testGetUserCount() {
        // Given
        long expectedCount = 5L;
        when(userRepository.count()).thenReturn(expectedCount);

        // When
        long actualCount = userService.getUserCount();

        // Then
        assertEquals(expectedCount, actualCount);
    }
}
