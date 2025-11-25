package com.jasonsjones.webapp.entities;

import java.time.OffsetDateTime;
import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;

public abstract class BaseEntity implements Persistable<UUID> {

    @Id
    @Column("id")
    protected UUID id;

    @Column("created_at")
    protected OffsetDateTime createdAt;

    @Column("updated_at")
    protected OffsetDateTime updatedAt;

    public BaseEntity() {
        this(UUID.randomUUID(), OffsetDateTime.now(), null);
    }

    BaseEntity(UUID id, OffsetDateTime createdAt, OffsetDateTime updatedAt) {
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

    @Override
    public boolean isNew() {
        return this.updatedAt == null;
    }
}
