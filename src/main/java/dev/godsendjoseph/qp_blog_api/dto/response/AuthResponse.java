package dev.godsendjoseph.qp_blog_api.dto.response;

public record AuthResponse(
        String accessToken,
        String refreshToken,
        long accessTokenExpiresIn,   // seconds
        UserResponse user
) {}