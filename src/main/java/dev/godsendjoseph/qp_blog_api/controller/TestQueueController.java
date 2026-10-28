package dev.godsendjoseph.qp_blog_api.controller;

import dev.godsendjoseph.qp_blog_api.config.ConditionalOnCache;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import dev.godsendjoseph.qp_blog_api.queue.producer.JobQueueProducer;

import java.util.Map;

@RestController
@RequestMapping("/v1/internal/test-queue")
@RequiredArgsConstructor
@Profile("dev")
@ConditionalOnCache
public class TestQueueController {

    private final JobQueueProducer jobQueueProducer;

//    @PostMapping("/email")
//    public String testEmail() {
//        jobQueueProducer.queueEmail("test@test.com", "Hello", "This is a test job");
//        return "Email job queued";
//    }

    @PostMapping("/otp-email")
    public String testOtpEmail() {
        jobQueueProducer.queueEmail(
                "godsend.joseph@vusionlabs.org",
                "Your verification code",
                "otp",
                Map.of("name", "Joseph", "otp", "482913", "expiryMinutes", 10)
        );
        return "OTP email job queued";
    }

    @PostMapping("/image")
    public String testImage() {
        jobQueueProducer.queueImageProcessing("https://example.com/image.jpg", "resize");
        return "Image job queued";
    }
}
