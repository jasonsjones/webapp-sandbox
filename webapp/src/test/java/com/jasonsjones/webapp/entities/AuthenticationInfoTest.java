package com.jasonsjones.webapp.entities;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class AuthenticationInfoTest {

    @Test
    void defaultConstructor_initializesFieldsToNull() {
        AuthenticationInfo authInfo = new AuthenticationInfo();

        assertNull(authInfo.getUserId(), "userId should be null for default constructor");
        assertNull(authInfo.getPasswordHash(), "passwordHash should be null for default constructor");
    }

    @Test
    void allArgsConstructor_setsFields() {
        UUID userId = UUID.randomUUID();
        AuthenticationInfo authInfo = new AuthenticationInfo(userId, "password123");

        assertEquals(userId, authInfo.getUserId());
        assertEquals("password123", authInfo.getPasswordHash());
    }

    @Test
    void setters_updateFields() {
        AuthenticationInfo authInfo = new AuthenticationInfo();
        UUID userId = UUID.randomUUID();

        authInfo.setUserId(userId);
        authInfo.setPasswordHash("newPassword");

        assertEquals(userId, authInfo.getUserId());
        assertEquals("newPassword", authInfo.getPasswordHash());
    }

    @Test
    void toString_returnsCorrectFormat() {
        UUID userId = UUID.randomUUID();
        AuthenticationInfo authInfo = new AuthenticationInfo(userId, "aPassword");

        String expected = "AuthenticationInfo [userId=" + userId + ", passwordHash=" + "aPassword" + "]";
        assertEquals(expected, authInfo.toString());
    }
}
