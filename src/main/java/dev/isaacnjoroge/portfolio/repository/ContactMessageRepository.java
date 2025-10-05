package dev.isaacnjoroge.portfolio.repository;

import dev.isaacnjoroge.portfolio.model.ContactMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {
    long countByEmailAndSentAtAfter(String email, LocalDateTime dateTime);
}