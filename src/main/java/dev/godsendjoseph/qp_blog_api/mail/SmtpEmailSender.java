package dev.godsendjoseph.qp_blog_api.mail;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "mailer.type", havingValue = "smtp")
@RequiredArgsConstructor
@Slf4j
public class SmtpEmailSender implements EmailSender{

    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    private final JavaMailSender mailSender;

    @Value("${mailer.from}")
    private String from;

    @Override
    public void send(String to, String subject, String htmlBody) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlBody, true); // true = treat as HTML
            helper.setFrom(from);
            mailSender.send(message);
            log.info("Email sent via SMTP to {}", to);
        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send email via SMTP", e);
        }
    }
}
