package dev.godsendjoseph.qp_blog_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import dev.godsendjoseph.qp_blog_api.model.RefreshToken;

import java.util.Optional;
import java.util.UUID;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID> {
    Optional<RefreshToken> findByTokenAndRevokedFalse(String token);
}