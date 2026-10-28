package dev.godsendjoseph.qp_blog_api.httpclient;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class RequestOptions {
    private final Map<String, String> headers = new HashMap<>();
    private Duration timeout;
    private boolean rawResponse = false;

    public static RequestOptions builder() {
        return new RequestOptions();
    }

    public static RequestOptions none() {
        return new RequestOptions();
    }

    public RequestOptions header(String key, String value) {
        headers.put(key, value);
        return this;
    }

    public RequestOptions authToken(String token) {
        headers.put("Authorization", "Bearer " + token);
        return this;
    }

    public RequestOptions apiKey(String headerName, String value) {
        headers.put(headerName, value);
        return this;
    }

    public RequestOptions timeout(Duration timeout) {
        this.timeout = timeout;
        return this;
    }

    public RequestOptions rawResponse() {
        this.rawResponse = true;
        return this;
    }

    public Map<String, String> getHeaders() { return headers; }
    public Duration getTimeout() { return timeout; }
    public boolean isRawResponse() { return rawResponse; }
}