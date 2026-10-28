package dev.godsendjoseph.qp_blog_api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;
import dev.godsendjoseph.qp_blog_api.dto.response.ApiResponse;

@RestController
@RequestMapping(path = "/")
@RequiredArgsConstructor
public class IndexController {

    @RequestMapping
    public RedirectView index() {
        return new RedirectView("/v1/health");
    }
}
