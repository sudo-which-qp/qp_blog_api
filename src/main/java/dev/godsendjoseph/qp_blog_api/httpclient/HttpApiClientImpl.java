package dev.godsendjoseph.qp_blog_api.httpclient;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Slf4j
public class HttpApiClientImpl implements HttpApiClient {

    private final RestClient restClient;
    private final HttpClientConfig config;
    private final JsonMapper objectMapper = new JsonMapper();

    public HttpApiClientImpl(HttpClientConfig config) {
        this.config = config;

        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout((int) config.timeout().toMillis());
        factory.setReadTimeout((int) config.timeout().toMillis());

        RestClient.Builder builder = RestClient.builder()
                .baseUrl(config.baseUrl())
                .requestFactory(factory)
                .defaultHeader("Accept", "application/json")
                .defaultHeader("Content-Type", "application/json");

        if (config.userAgent() != null) {
            builder.defaultHeader("User-Agent", config.userAgent());
        }
        if (config.defaultHeaders() != null) {
            config.defaultHeaders().forEach(builder::defaultHeader);
        }

        this.restClient = builder.build();
    }

    @Override
    public HttpApiResponse<JsonNode> get(String path, RequestOptions options) {
        return execute(HttpMethod.GET, path, null, JsonNode.class, options);
    }

    @Override
    public <T> HttpApiResponse<T> get(String path, Class<T> responseType, RequestOptions options) {
        return execute(HttpMethod.GET, path, null, responseType, options);
    }

    @Override
    public HttpApiResponse<JsonNode> post(String path, Object body, RequestOptions options) {
        return execute(HttpMethod.POST, path, body, JsonNode.class, options);
    }

    @Override
    public <T> HttpApiResponse<T> post(String path, Object body, Class<T> responseType, RequestOptions options) {
        return execute(HttpMethod.POST, path, body, responseType, options);
    }

    @Override
    public HttpApiResponse<JsonNode> put(String path, Object body, RequestOptions options) {
        return execute(HttpMethod.PUT, path, body, JsonNode.class, options);
    }

    @Override
    public <T> HttpApiResponse<T> put(String path, Object body, Class<T> responseType, RequestOptions options) {
        return execute(HttpMethod.PUT, path, body, responseType, options);
    }

    @Override
    public HttpApiResponse<JsonNode> patch(String path, Object body, RequestOptions options) {
        return execute(HttpMethod.PATCH, path, body, JsonNode.class, options);
    }

    @Override
    public <T> HttpApiResponse<T> patch(String path, Object body, Class<T> responseType, RequestOptions options) {
        return execute(HttpMethod.PATCH, path, body, responseType, options);
    }

    @Override
    public HttpApiResponse<JsonNode> delete(String path, RequestOptions options) {
        return execute(HttpMethod.DELETE, path, null, JsonNode.class, options);
    }

    @Override
    public <T> HttpApiResponse<T> delete(String path, Class<T> responseType, RequestOptions options) {
        return execute(HttpMethod.DELETE, path, null, responseType, options);
    }

    private <T> HttpApiResponse<T> execute(HttpMethod method, String path, Object body,
                                           Class<T> responseType, RequestOptions options) {
        int attempts = Math.max(1, config.retryCount() + 1);
        RuntimeException lastError = null;

        for (int attempt = 1; attempt <= attempts; attempt++) {
            try {
                return doExecute(method, path, body, responseType, options);
            } catch (ApiHttpException e) {
                throw e; // real API errors (4xx/5xx) are not retried — same as your Go version only retrying on transport failure
            } catch (RuntimeException e) {
                lastError = e;
                log.warn("{} {} attempt {}/{} failed: {}", method, path, attempt, attempts, e.getMessage());
                if (attempt < attempts) sleep(config.retryDelay());
            }
        }
        throw lastError;
    }

    @SuppressWarnings("unchecked")
    private <T> HttpApiResponse<T> doExecute(HttpMethod method, String path, Object body,
                                             Class<T> responseType, RequestOptions options) {
        RestClient.RequestBodySpec spec = (RestClient.RequestBodySpec) restClient.method(method).uri(path);

        if (options != null) {
            options.getHeaders().forEach(spec::header);
        }
        if (body != null) {
            spec.body(body);
        }

        return spec.exchange((request, response) -> {
            byte[] responseBody = response.getBody().readAllBytes();
            int statusCode = response.getStatusCode().value();
            boolean success = response.getStatusCode().is2xxSuccessful();

            Map<String, String> headersMap = new HashMap<>();
            HttpHeaders httpHeaders = response.getHeaders();
            httpHeaders.forEach((key, values) -> {
                if (!values.isEmpty()) headersMap.put(key, values.get(0));
            });

            log.info("{} {} -> {}", method, path, statusCode);

            boolean rawMode = options != null && options.isRawResponse();
            T data = null;
            JsonNode jsonNode = null;

            if (rawMode) {
                data = (T) new String(responseBody);
            } else if (responseBody.length > 0) {
                try {
                    jsonNode = objectMapper.readTree(responseBody);
                    data = responseType.equals(JsonNode.class)
                            ? (T) jsonNode
                            : objectMapper.treeToValue(jsonNode, responseType);
                } catch (Exception e) {
                    if (success) throw new RuntimeException("Invalid JSON response", e);
                    log.error("Failed to parse error response body: {}", e.getMessage());
                }
            }

            if (success) {
                return new HttpApiResponse<>(statusCode, headersMap, responseBody, data, true);
            }

            throw new ApiHttpException(statusCode, extractErrorMessage(jsonNode, statusCode));
        });
    }

    private String extractErrorMessage(JsonNode jsonNode, int statusCode) {
        if (jsonNode != null && jsonNode.isObject()) {
            for (String field : new String[]{"message", "error", "responseMessage", "errorMessage", "description"}) {
                JsonNode value = jsonNode.get(field);
                if (value != null && value.isTextual() && !value.asText().isBlank()) {
                    return value.asText();
                }
            }
        }
        return switch (statusCode) {
            case 400 -> "Bad Request";
            case 401 -> "Unauthorized access";
            case 403 -> "Forbidden access";
            case 404 -> "Resource not found";
            case 500 -> "Internal server error";
            default -> "Unexpected response: " + statusCode;
        };
    }

    private void sleep(Duration duration) {
        try {
            Thread.sleep(duration.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}