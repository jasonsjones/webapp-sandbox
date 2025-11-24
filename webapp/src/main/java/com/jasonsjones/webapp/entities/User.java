package com.jasonsjones.webapp.entities;

import java.time.OffsetDateTime;
import java.util.UUID;

public class User extends BaseEntity {

    private String firstName;
    private String lastName;
    private String email;

    public User() {
        super(null, null, null);
    }

    public User(UUID id, OffsetDateTime createdAt, OffsetDateTime updatedAt,
                String firstName, String lastName, String email) {
        super(id, createdAt, updatedAt);
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;   
    }

    @Override
    public String toString() {
        return String.format("User{id=%s, firstName='%s', lastName='%s', email='%s', createdAt=%s, updatedAt=%s}",
                id, firstName, lastName, email, createdAt, updatedAt);
    }
}
