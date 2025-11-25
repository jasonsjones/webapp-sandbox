package com.jasonsjones.webapp.entities;

import java.time.OffsetDateTime;
import java.util.UUID;

import org.springframework.data.annotation.Id;

public abstract class BaseEntity {

    @Id
    protected UUID id;
    protected OffsetDateTime createdAt;
    protected OffsetDateTime updatedAt;

    public BaseEntity() {
        this(UUID.randomUUID(), OffsetDateTime.now(), null);
    }

    private BaseEntity(UUID id, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
