package dev.isaacnjoroge.portfolio.service;

import dev.isaacnjoroge.portfolio.config.ApplicationProperties;
import dev.isaacnjoroge.portfolio.dto.ContactRequest;
import dev.isaacnjoroge.portfolio.exception.RateLimitException;
import dev.isaacnjoroge.portfolio.model.ContactMessage;
import dev.isaacnjoroge.portfolio.repository.ContactMessageRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ContactServiceTest {

    @Mock
    private ContactMessageRepository contactMessageRepository;

    @Mock
    private EmailService emailService;

    @Mock
    private ApplicationProperties applicationProperties;

    @Mock
    private ApplicationProperties.ContactProperties contactProperties;

    @Mock
    private ApplicationProperties.FeaturesProperties featuresProperties;

    @InjectMocks
    private ContactService contactService;

    private ContactRequest validRequest;

    @BeforeEach
    void setUp() {
        validRequest = new ContactRequest();
        validRequest.setName("John Doe");
        validRequest.setEmail("john@example.com");
        validRequest.setMessage("Test message");

        when(applicationProperties.getFeatures()).thenReturn(featuresProperties);
        when(applicationProperties.getContact()).thenReturn(contactProperties);
        when(featuresProperties.isRateLimiting()).thenReturn(true);
        when(contactProperties.getMaxMessagesPerHour()).thenReturn(3);
    }

    @Test
    void saveContactMessage_ShouldSaveSuccessfully_WhenUnderRateLimit() {
        when(contactMessageRepository.countByEmailAndSentAtAfter(eq("john@example.com"), any(LocalDateTime.class)))
                .thenReturn(2L);

        when(featuresProperties.isEmailNotifications()).thenReturn(true);

        contactService.saveContactMessage(validRequest);

        ArgumentCaptor<ContactMessage> messageCaptor = ArgumentCaptor.forClass(ContactMessage.class);
        verify(contactMessageRepository).save(messageCaptor.capture());
        verify(emailService).sendContactNotification(validRequest);

        ContactMessage savedMessage = messageCaptor.getValue();
        assertEquals("John Doe", savedMessage.getName());
        assertEquals("john@example.com", savedMessage.getEmail());
        assertEquals("Test message", savedMessage.getMessage());
        assertNotNull(savedMessage.getSentAt());
    }

    @Test
    void saveContactMessage_ShouldThrowRateLimitException_WhenOverRateLimit() {
        when(contactMessageRepository.countByEmailAndSentAtAfter(eq("john@example.com"), any(LocalDateTime.class)))
                .thenReturn(3L);

        RateLimitException exception = assertThrows(RateLimitException.class,
                () -> contactService.saveContactMessage(validRequest));

        assertEquals("Too many messages. Please try again later.", exception.getMessage());
        verify(contactMessageRepository, never()).save(any());
        verify(emailService, never()).sendContactNotification(any());
    }
}