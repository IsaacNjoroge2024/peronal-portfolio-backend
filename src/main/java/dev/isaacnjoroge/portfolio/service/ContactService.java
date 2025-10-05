package dev.isaacnjoroge.portfolio.service;

import dev.isaacnjoroge.portfolio.config.ApplicationProperties;
import dev.isaacnjoroge.portfolio.dto.ContactRequest;
import dev.isaacnjoroge.portfolio.exception.RateLimitException;
import dev.isaacnjoroge.portfolio.model.ContactMessage;
import dev.isaacnjoroge.portfolio.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContactService {

    private final ContactMessageRepository contactMessageRepository;
    private final EmailService emailService;
    private final ApplicationProperties properties;

    public void saveContactMessage(ContactRequest request) {
        // Rate limiting using configuration
        if (properties.getFeatures().isRateLimiting()) {
            LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);
            long messageCount = contactMessageRepository.countByEmailAndSentAtAfter(
                    request.getEmail(),
                    oneHourAgo
            );

            int maxMessages = properties.getContact().getMaxMessagesPerHour();
            if (messageCount >= maxMessages) {
                log.warn("Rate limit exceeded for email: {}", request.getEmail());
                throw new RateLimitException("Too many messages. Please try again later.");
            }
        }

        // Save message
        ContactMessage message = ContactMessage.builder()
                .name(request.getName())
                .email(request.getEmail())
                .message(request.getMessage())
                .sentAt(LocalDateTime.now())
                .build();

        contactMessageRepository.save(message);
        log.info("Contact message saved from: {}", request.getEmail());

        // Send email notification if enabled
        if (properties.getFeatures().isEmailNotifications()) {
            emailService.sendContactNotification(request);
        }
    }
}