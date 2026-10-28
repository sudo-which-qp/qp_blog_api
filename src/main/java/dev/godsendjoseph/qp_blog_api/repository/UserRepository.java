package dev.godsendjoseph.qp_blog_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import dev.godsendjoseph.qp_blog_api.model.User;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    int deleteByCreatedAtBefore(LocalDateTime cutoff);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
