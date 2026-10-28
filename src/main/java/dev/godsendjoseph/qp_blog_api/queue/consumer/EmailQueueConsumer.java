package dev.godsendjoseph.qp_blog_api.queue.consumer;

import dev.godsendjoseph.qp_blog_api.config.ConditionalOnRabbit;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import dev.godsendjoseph.qp_blog_api.mail.EmailSender;
import dev.godsendjoseph.qp_blog_api.mail.EmailTemplateService;
import dev.godsendjoseph.qp_blog_api.queue.message.EmailJobMessage;

import static dev.godsendjoseph.qp_blog_api.config.RabbitMQConfig.EMAIL_QUEUE;

@Component
@Slf4j
@RequiredArgsConstructor
@ConditionalOnRabbit
public class EmailQueueConsumer {
    private final EmailTemplateService templateService;
    private final EmailSender emailSender;

    @RabbitListener(queues = EMAIL_QUEUE)
    public void handleEmailJob(EmailJobMessage message) {
        String htmlBody = templateService.render(message.getTemplateName(), message.getVariables());
        emailSender.send(message.getTo(), message.getSubject(), htmlBody);
        log.info("Email job processed: to={}, template={}", message.getTo(), message.getTemplateName());
    }
}