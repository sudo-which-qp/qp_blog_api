package dev.godsendjoseph.qp_blog_api.cron;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import dev.godsendjoseph.qp_blog_api.repository.UserRepository;

import java.time.LocalDateTime;

@Component
@Slf4j
@RequiredArgsConstructor
public class CleanupUsersTask {
    private final UserRepository userRepository;

    // Runs every day at 2:00 AM
    @Scheduled(cron = "0 0 2 * * *")
    @Transactional
    public void cleanupOldTestUsers() {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(30);
        int deleted = userRepository.deleteByCreatedAtBefore(cutoff);

        if (deleted > 0) {
            log.info("Cleanup: removed {} users older than 30 days", deleted);
        }
    }
}
