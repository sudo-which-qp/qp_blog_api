package dev.godsendjoseph.qp_blog_api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import dev.godsendjoseph.qp_blog_api.dto.request.SeedRequest;
import dev.godsendjoseph.qp_blog_api.dto.response.ApiResponse;
import dev.godsendjoseph.qp_blog_api.service.SeederService;

@RestController
@RequestMapping("/v1/internal/seed")
@Profile("dev")
@RequiredArgsConstructor
public class SeederController {
    private final SeederService seederService;

    @PostMapping
    public ResponseEntity<ApiResponse<String>> seed(@RequestBody SeedRequest request) {
        int usersCreated = seederService.seedUsers(request.getUsers());

        return ResponseEntity.ok(
                ApiResponse.success(HttpStatus.OK, "Seeding complete", usersCreated + " users created")
        );
    }
}
