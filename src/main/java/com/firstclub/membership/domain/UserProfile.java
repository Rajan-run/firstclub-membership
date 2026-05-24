package com.firstclub.membership.domain;

import java.time.LocalDateTime;

public record UserProfile(
        String userId,
        String name,
        String email,
        String cohort,
        LocalDateTime createdAt
) {}
