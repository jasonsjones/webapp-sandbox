package com.jasonsjones.webapp.entities;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void defaultConstructor_initializesFieldsToNull() {
        User user = new User();

        assertNull(user.getFirstName(), "firstName should be null for default constructor");
        assertNull(user.getLastName(), "lastName should be null for default constructor");
        assertNull(user.getEmail(), "email should be null for default constructor");
    }

    @Test
    void allArgsConstructor_setsFields() {
        User user = new User("Jane", "Doe", "jane.doe@example.com");

        assertEquals("Jane", user.getFirstName());
        assertEquals("Doe", user.getLastName());
        assertEquals("jane.doe@example.com", user.getEmail());
    }

    @Test
    void setters_updateFields() {
        User user = new User();

        user.setFirstName("Alice");
        user.setLastName("Smith");
        user.setEmail("alice.smith@example.com");

        assertEquals("Alice", user.getFirstName());
        assertEquals("Smith", user.getLastName());
        assertEquals("alice.smith@example.com", user.getEmail());
    }

    @Test
    void toString_returnsCorrectFormat() {
        User user = new User("Ed", "Baldwin", "ed.baldwin@example.com");

        String expected = "User{" +
                "id=" + user.getId() +
                ", firstName='Ed'" +
                ", lastName='Baldwin'" +
                ", email='ed.baldwin@example.com'" +
                ", authenticationInfo=null" +
                ", createdAt=" + user.getCreatedAt() +
                ", updatedAt=" + null +
                '}';
        assertEquals(expected, user.toString());
    }
}
