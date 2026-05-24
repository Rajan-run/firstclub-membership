package com.firstclub.membership.dto;

import java.time.LocalDateTime;

public record UserResponse(
        String userId,
        String name,
        String email,
        String cohort,
        LocalDateTime createdAt
) {}
