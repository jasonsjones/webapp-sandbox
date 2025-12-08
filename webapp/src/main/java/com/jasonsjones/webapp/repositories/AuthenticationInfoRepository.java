package com.jasonsjones.webapp.repositories;

import java.util.UUID;

import org.springframework.data.repository.ListCrudRepository;

import com.jasonsjones.webapp.entities.AuthenticationInfo;

public interface AuthenticationInfoRepository extends ListCrudRepository<AuthenticationInfo, UUID> {
    AuthenticationInfo findByUserId(UUID userId);
}
