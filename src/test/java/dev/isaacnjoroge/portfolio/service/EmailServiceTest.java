package dev.isaacnjoroge.portfolio.service;

import dev.isaacnjoroge.portfolio.config.ApplicationProperties;
import dev.isaacnjoroge.portfolio.dto.ContactRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private ApplicationProperties applicationProperties;

    @Mock
    private ApplicationProperties.ContactProperties contactProperties;

    @InjectMocks
    private EmailService emailService;

    private ContactRequest contactRequest;

    @BeforeEach
    void setUp() {
        contactRequest = new ContactRequest();
        contactRequest.setName("John Doe");
        contactRequest.setEmail("john@example.com");
        contactRequest.setMessage("Test message");

        when(applicationProperties.getContact()).thenReturn(contactProperties);
        when(contactProperties.getRecipientEmail()).thenReturn("isaacnj02@gmail.com");
    }

    @Test
    void sendContactNotification_ShouldSendEmail_WhenCalled() {
        emailService.sendContactNotification(contactRequest);

        ArgumentCaptor<SimpleMailMessage> messageCaptor = ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender).send(messageCaptor.capture());

        SimpleMailMessage sentMessage = messageCaptor.getValue();
        assertArrayEquals(new String[]{"isaacnj02@gmail.com"}, sentMessage.getTo());
        assertEquals("New Portfolio Contact: John Doe", sentMessage.getSubject());
        assertNotNull(sentMessage.getText());
        assertTrue(sentMessage.getText().contains("John Doe"));
        assertTrue(sentMessage.getText().contains("john@example.com"));
        assertTrue(sentMessage.getText().contains("Test message"));
    }

    @Test
    void sendContactNotification_ShouldHandleException_WhenMailSenderFails() {
        doThrow(new RuntimeException("Mail server error")).when(mailSender).send(any(SimpleMailMessage.class));

        // should not throw exception
        assertDoesNotThrow(() -> emailService.sendContactNotification(contactRequest));
    }
}