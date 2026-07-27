package com.visitorcontrol.domain.repository;

import com.visitorcontrol.domain.entity.users.User;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository {
    void save(User user);
    Optional<User> findById(UUID id);
}