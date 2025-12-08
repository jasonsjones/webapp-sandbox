package com.jasonsjones.webapp.repositories;


import com.jasonsjones.webapp.entities.User;
import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

public interface UserRepository extends ListCrudRepository<User, UUID> {
    User findUserByEmail(String email);
}
