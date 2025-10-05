package dev.isaacnjoroge.portfolio.service;

import dev.isaacnjoroge.portfolio.config.ApplicationProperties;
import dev.isaacnjoroge.portfolio.dto.ContactRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;
    private final ApplicationProperties properties;

    public void sendContactNotification(ContactRequest request) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(properties.getContact().getRecipientEmail());
            message.setSubject("New Portfolio Contact: " + request.getName());
            message.setText(String.format("""
                New contact message from your portfolio:
                
                Name: %s
                Email: %s
                
                Message:
                %s
                """, request.getName(), request.getEmail(), request.getMessage()));

            mailSender.send(message);
            log.info("Contact notification sent for: {}", request.getEmail());
        } catch (Exception e) {
            log.error("Failed to send email notification", e);
        }
    }
}