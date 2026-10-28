package dev.godsendjoseph.qp_blog_api.queue.producer;

import dev.godsendjoseph.qp_blog_api.config.ConditionalOnRabbit;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import dev.godsendjoseph.qp_blog_api.queue.message.EmailJobMessage;
import dev.godsendjoseph.qp_blog_api.queue.message.ImageJobMessage;

import java.util.Map;

import static dev.godsendjoseph.qp_blog_api.config.RabbitMQConfig.*;

@Service
@RequiredArgsConstructor
@ConditionalOnRabbit
public class JobQueueProducer {

    private final RabbitTemplate rabbitTemplate;

    public void queueEmail(String to, String subject, String templateName, Map<String, Object> variables) {
        rabbitTemplate.convertAndSend(JOBS_EXCHANGE, EMAIL_ROUTING_KEY,
                new EmailJobMessage(to, subject, templateName, variables));
    }
    public void queueImageProcessing(String imageUrl, String operation) {
        rabbitTemplate.convertAndSend(JOBS_EXCHANGE, IMAGE_ROUTING_KEY,
                new ImageJobMessage(imageUrl, operation));
    }
}