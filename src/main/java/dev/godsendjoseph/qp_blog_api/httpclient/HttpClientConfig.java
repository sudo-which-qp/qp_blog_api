package dev.godsendjoseph.qp_blog_api.httpclient;

import java.time.Duration;
import java.util.Map;

public record HttpClientConfig(
        String baseUrl,
        Duration timeout,
        int retryCount,
        Duration retryDelay,
        String userAgent,
        Map<String, String> defaultHeaders
) {
    public static HttpClientConfig defaults(String baseUrl) {
        return new HttpClientConfig(baseUrl, Duration.ofSeconds(30), 0, Duration.ofSeconds(2), null, Map.of());
    }
}