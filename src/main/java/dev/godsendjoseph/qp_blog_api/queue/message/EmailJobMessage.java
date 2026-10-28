package dev.godsendjoseph.qp_blog_api.queue.message;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmailJobMessage {
    private String to;
    private String subject;
    private String templateName;
    private Map<String, Object> variables;
}