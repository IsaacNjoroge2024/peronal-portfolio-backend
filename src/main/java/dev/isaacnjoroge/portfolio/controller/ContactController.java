package dev.isaacnjoroge.portfolio.controller;

import dev.isaacnjoroge.portfolio.dto.ContactRequest;
import dev.isaacnjoroge.portfolio.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/contact")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "https://isaacnjoroge.dev"})
public class ContactController {

    private final ContactService contactService;

    @PostMapping
    public ResponseEntity<Map<String, String>> submitContact(@Valid @RequestBody ContactRequest request) {
        contactService.saveContactMessage(request);
        return ResponseEntity.ok(Map.of("message", "Message sent successfully!"));
    }
}