package dev.godsendjoseph.qp_blog_api.queue.consumer;

import dev.godsendjoseph.qp_blog_api.config.ConditionalOnRabbit;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import dev.godsendjoseph.qp_blog_api.queue.message.ImageJobMessage;

import static dev.godsendjoseph.qp_blog_api.config.RabbitMQConfig.IMAGE_QUEUE;

@Component
@Slf4j
@ConditionalOnRabbit
public class ImageQueueConsumer {

    @RabbitListener(queues = IMAGE_QUEUE)
    public void handleImageJob(ImageJobMessage message) {
        log.info("Processing image job: url={}, operation={}", message.getImageUrl(), message.getOperation());
    }
}