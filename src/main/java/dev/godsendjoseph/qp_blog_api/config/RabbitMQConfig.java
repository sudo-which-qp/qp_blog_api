package dev.godsendjoseph.qp_blog_api.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String JOBS_EXCHANGE = "jobs-exchange";

    public static final String EMAIL_QUEUE = "email-queue";
    public static final String EMAIL_ROUTING_KEY = "job.email";

    public static final String IMAGE_QUEUE = "image-processing-queue";
    public static final String IMAGE_ROUTING_KEY = "job.image";

    @Bean
    public DirectExchange jobsExchange() {
        return new DirectExchange(JOBS_EXCHANGE);
    }

    @Bean
    public Queue emailQueue() {
        return new Queue(EMAIL_QUEUE, true);
    }

    @Bean
    public Binding emailBinding(Queue emailQueue, DirectExchange jobsExchange) {
        return BindingBuilder.bind(emailQueue).to(jobsExchange).with(EMAIL_ROUTING_KEY);
    }

    @Bean
    public Queue imageQueue() {
        return new Queue(IMAGE_QUEUE, true);
    }

    @Bean
    public Binding imageBinding(Queue imageQueue, DirectExchange jobsExchange) {
        return BindingBuilder.bind(imageQueue).to(jobsExchange).with(IMAGE_ROUTING_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
