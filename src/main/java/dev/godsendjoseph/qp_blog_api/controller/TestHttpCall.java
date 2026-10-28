package dev.godsendjoseph.qp_blog_api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import dev.godsendjoseph.qp_blog_api.dto.response.ApiResponse;
import dev.godsendjoseph.qp_blog_api.httpclient.*;
import tools.jackson.databind.JsonNode;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/v1/internal/http-call")
@RequiredArgsConstructor
public class TestHttpCall {

    HttpApiClient client = HttpApiClients.create(
            new HttpClientConfig(
                    "https://jsonplaceholder.typicode.com",
                    Duration.ofSeconds(10),
                    3, Duration.ofSeconds(2),
                    "MyApp/1.0",
                    Map.of())
    );

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<JsonNode>> getUsers() {
        HttpApiResponse<JsonNode> response = client.get("/users", RequestOptions.none());
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Users fetched", response.getData()));
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<ApiResponse<JsonNode>> getUsers(@PathVariable("id") String id) {
        HttpApiResponse<JsonNode> response = client.get("/users/" + id, RequestOptions.none());
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Users fetched", response.getData()));
    }

}
