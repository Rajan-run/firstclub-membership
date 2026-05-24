package com.firstclub.membership.service;

import com.firstclub.membership.domain.UserProfile;
import com.firstclub.membership.dto.CreateUserRequest;
import com.firstclub.membership.dto.UserResponse;
import com.firstclub.membership.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse createUser(CreateUserRequest request) {
        UserProfile candidate = new UserProfile(
                request.userId(),
                request.name(),
                request.email(),
                request.cohort(),
                LocalDateTime.now()
        );

        UserProfile stored = userRepository.createIfAbsent(candidate);
        if (!stored.createdAt().equals(candidate.createdAt())) {
            throw new IllegalStateException("User already exists for userId: " + request.userId());
        }
        return toResponse(stored);
    }

    public UserResponse getUser(String userId) {
        return userRepository.findById(userId)
                .map(this::toResponse)
                .orElseThrow(() -> new IllegalArgumentException("User not found for userId: " + userId));
    }

    public List<UserResponse> listUsers() {
        return userRepository.findAll().stream().map(this::toResponse).toList();
    }

    public void ensureUserExists(String userId) {
        if (userRepository.findById(userId).isEmpty()) {
            throw new IllegalArgumentException("User not found for userId: " + userId + ". Create user first using POST /api/users");
        }
    }

    private UserResponse toResponse(UserProfile profile) {
        return new UserResponse(
                profile.userId(),
                profile.name(),
                profile.email(),
                profile.cohort(),
                profile.createdAt()
        );
    }
}
