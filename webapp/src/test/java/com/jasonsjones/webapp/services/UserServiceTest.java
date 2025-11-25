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
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNull;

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
    public void testGetAllUsers() {
        // Given
        User user1 = new User("Jason", "Jones", "jason.jones@test.com");
        User user2 = new User("James", "Smith", "james.smith@test.com");
        List<User> expectedUsers = Arrays.asList(user1, user2);

        when(userRepository.findAll()).thenReturn(expectedUsers);

        // When
        List<User> actualUsers = userService.getAllUsers();

        // Then
        assertEquals(expectedUsers.size(), actualUsers.size());
        assertEquals(expectedUsers, actualUsers);
    }

    @Test
    public void testGetUserById() {
        // Given
        UUID userId = UUID.randomUUID();
        User expectedUser = new User("Jason", "Jones", "jason.jones@test.com");
        when(userRepository.findById(userId)).thenReturn(Optional.of(expectedUser));

        // When
        User actualUser = userService.getUserById(userId);

        // Then
        assertEquals(expectedUser, actualUser);
    }

    @Test
    public void testGetUserByIdNotFound() {
        // Given
        UUID userId = UUID.randomUUID();
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // When
        User actualUser = userService.getUserById(userId);

        // Then
        assertNull(actualUser);
    }

    @Test
    public void testDeleteUserById() {
        // Given
        UUID userId = UUID.randomUUID();

        // When
        userService.deleteUserById(userId);

        // Then
        // Verify that deleteById was called on the repository
        verify(userRepository).deleteById(userId);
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
