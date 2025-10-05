package dev.isaacnjoroge.portfolio.service;

import dev.isaacnjoroge.portfolio.dto.ExperienceDTO;
import dev.isaacnjoroge.portfolio.model.Experience;
import dev.isaacnjoroge.portfolio.repository.ExperienceRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExperienceServiceTest {

    @Mock
    private ExperienceRepository experienceRepository;

    @InjectMocks
    private ExperienceService experienceService;

    @Test
    void getAllExperience_ShouldReturnExperienceDTOs() {
        Experience experience = Experience.builder()
                .id(1L)
                .company("Tech Company")
                .position("Backend Engineer")
                .description("Building systems")
                .startDate(LocalDate.of(2024, 1, 1))
                .endDate(null)
                .achievements(Arrays.asList("Built API", "Improved performance"))
                .technologies(Arrays.asList("Java", "Spring Boot"))
                .build();

        when(experienceRepository.findAllByOrderByStartDateDesc()).thenReturn(Arrays.asList(experience));

        List<ExperienceDTO> result = experienceService.getAllExperience();

        assertEquals(1, result.size());
        ExperienceDTO dto = result.getFirst();
        assertEquals("Tech Company", dto.getCompany());
        assertEquals("Backend Engineer", dto.getPosition());
        assertEquals(Arrays.asList("Built API", "Improved performance"), dto.getAchievements());
    }
}