package dev.godsendjoseph.qp_blog_api.queue.message;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class ImageJobMessage {
    private String imageUrl;
    private String operation;
}