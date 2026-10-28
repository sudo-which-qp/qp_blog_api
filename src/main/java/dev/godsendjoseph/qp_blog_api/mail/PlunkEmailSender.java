package dev.godsendjoseph.qp_blog_api.mail;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
@ConditionalOnProperty(name = "mailer.type", havingValue = "plunk")
@Slf4j
public class PlunkEmailSender implements EmailSender {
    private final RestClient restClient = RestClient.create();

    @Value("${plunk.api.url}")
    private String apiUrl;

    @Value("${plunk.api.key}")
    private String apiKey;

    @Value("${mailer.from}")
    private String from;

    private static final int MAX_RETRIES = 3;
    private static final long RETRY_DELAY_MS = 5000;

    @Override
    public void send(String to, String subject, String htmlBody) {
        Map<String, Object> payload = Map.of(
                "to", to, "subject", subject, "body", htmlBody, "from", from
        );

        RuntimeException lastError = null;

        for (int attempt = 1; attempt <= MAX_RETRIES; attempt++) {
            try {
                restClient.post()
                        .uri(apiUrl)
                        .header("Authorization", "Bearer " + apiKey)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(payload)
                        .retrieve()
                        .toBodilessEntity();

                log.info("Email sent via Plunk to {} (attempt {})", to, attempt);
                return;
            } catch (RuntimeException e) {
                lastError = e;
                log.warn("Plunk send attempt {}/{} failed: {}", attempt, MAX_RETRIES, e.getMessage());
                if (attempt < MAX_RETRIES) sleep(RETRY_DELAY_MS);
            }
        }

        throw new RuntimeException("Failed to send email via Plunk after " + MAX_RETRIES + " attempts", lastError);
    }

    private void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
