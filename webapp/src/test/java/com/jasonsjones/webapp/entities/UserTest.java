package com.jasonsjones.webapp.entities;

import org.junit.jupiter.api.Test;
import java.time.OffsetDateTime;
import java.util.UUID;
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
        UUID id = UUID.randomUUID();
        OffsetDateTime created = OffsetDateTime.now();
        OffsetDateTime updated = created.plusMinutes(5);

        User user = new User(id, created, updated, "Jane", "Doe", "jane.doe@example.com");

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
        UUID id = UUID.randomUUID();
        OffsetDateTime created = OffsetDateTime.now();
        OffsetDateTime updated = created.plusMinutes(10);
        User user = new User(id, created, updated, "Ed", "Baldwin", "ed.baldwin@example.com");

        String expected = "User{" +
                "id=" + id +
                ", firstName='Ed'" +
                ", lastName='Baldwin'" +
                ", email='ed.baldwin@example.com'" +
                ", createdAt=" + created +
                ", updatedAt=" + updated +
                '}';
        assertEquals(expected, user.toString());
    }
}
