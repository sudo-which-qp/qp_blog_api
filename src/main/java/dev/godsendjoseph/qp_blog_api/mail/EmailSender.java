package dev.godsendjoseph.qp_blog_api.mail;

public interface EmailSender {
    void send(String to, String subject, String htmlBody);
}
