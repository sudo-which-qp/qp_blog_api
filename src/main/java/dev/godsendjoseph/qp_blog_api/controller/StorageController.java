package dev.godsendjoseph.qp_blog_api.controller;

import dev.godsendjoseph.qp_blog_api.config.ConditionalOnStorage;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import dev.godsendjoseph.qp_blog_api.dto.response.ApiResponse;
import dev.godsendjoseph.qp_blog_api.storage.StorageService;

import java.time.Duration;

@RestController
@RequestMapping("/v1/internal/storage")
@RequiredArgsConstructor
@Profile("dev")
@ConditionalOnStorage
public class StorageController {
    private final StorageService storageService;

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse<String>> upload(@RequestParam("file") MultipartFile file) {
        String key = storageService.upload(file);
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "File uploaded", key));
    }

    @GetMapping("/url/{key}")
    public ResponseEntity<ApiResponse<String>> getUrl(@PathVariable String key) {
        String url = storageService.getPresignedUrl(key, Duration.ofMinutes(15));
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Presigned URL generated", url));
    }

    @DeleteMapping("/{key}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String key) {
        storageService.delete(key);
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "File deleted", null));
    }
}
