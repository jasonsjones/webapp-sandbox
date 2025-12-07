package com.jasonsjones.webapp.entities;

import java.util.UUID;

import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("authentication_info")
public class AuthenticationInfo extends BaseEntity {
    @Column("user_id")
    private UUID userId;

    @Column("password_hash")
    private String passwordHash;

    public AuthenticationInfo() {
        super();
    }

    public AuthenticationInfo(UUID userId, String passwordHash) {
        super();
        this.userId = userId;
        this.passwordHash = passwordHash;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    @Override
    public String toString() {
        return "AuthenticationInfo [userId=" + userId + ", passwordHash=" + passwordHash + "]";
    }
}
