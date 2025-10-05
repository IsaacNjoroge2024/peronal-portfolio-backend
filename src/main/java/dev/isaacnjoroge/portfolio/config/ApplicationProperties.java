package dev.isaacnjoroge.portfolio.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "portfolio")
@Component
@Data
@Validated
public class ApplicationProperties {

    @Valid
    private ContactProperties contact = new ContactProperties();

    @Valid
    private FeaturesProperties features = new FeaturesProperties();

    @Data
    public static class ContactProperties {
        @NotBlank
        @Email
        private String recipientEmail = "isaacnj02@gmail.com";

        @Min(1)
        @Max(10)
        private int maxMessagesPerHour = 3;
    }

    @Data
    public static class FeaturesProperties {
        private boolean emailNotifications = true;
        private boolean rateLimiting = true;
    }
}