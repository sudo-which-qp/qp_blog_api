package dev.godsendjoseph.qp_blog_api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import dev.godsendjoseph.qp_blog_api.dto.response.ApiResponse;

import java.util.Map;

@RestController
@RequestMapping(path = "/v1/health")
@RequiredArgsConstructor
public class HealthController {

    @GetMapping
    public ResponseEntity<ApiResponse> health() {
        double version = 0.1;
        Map<String, String> data = Map.of(
                "env", System.getenv("SPRING_PROFILES_ACTIVE") != null ?
                        System.getenv("SPRING_PROFILES_ACTIVE") : "local",
                "version", String.valueOf(version)
        );
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Service is up and running", data));
    }
}
