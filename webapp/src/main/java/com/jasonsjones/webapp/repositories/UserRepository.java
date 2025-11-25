package com.jasonsjones.webapp.repositories;

import org.springframework.data.repository.ListCrudRepository;
import com.jasonsjones.webapp.entities.User;

import java.util.UUID;

public interface UserRepository extends ListCrudRepository<User, UUID> {
}
