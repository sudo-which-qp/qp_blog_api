package dev.godsendjoseph.qp_blog_api.dto.response;

import dev.godsendjoseph.qp_blog_api.model.User;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String email,
        String name,
        User.Role role,
        boolean emailVerified,
        LocalDateTime createdAt
) {}