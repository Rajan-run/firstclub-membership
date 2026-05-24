package com.firstclub.membership.repository;

import com.firstclub.membership.domain.UserProfile;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class UserRepository {
    private final ConcurrentMap<String, UserProfile> users = new ConcurrentHashMap<>();

    public UserProfile createIfAbsent(UserProfile user) {
        return users.computeIfAbsent(user.userId(), ignored -> user);
    }

    public Optional<UserProfile> findById(String userId) {
        return Optional.ofNullable(users.get(userId));
    }

    public Collection<UserProfile> findAll() {
        return users.values();
    }
}
