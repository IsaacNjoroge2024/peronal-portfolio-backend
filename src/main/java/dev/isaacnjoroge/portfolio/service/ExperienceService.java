package dev.isaacnjoroge.portfolio.service;

import dev.isaacnjoroge.portfolio.dto.ExperienceDTO;
import dev.isaacnjoroge.portfolio.model.Experience;
import dev.isaacnjoroge.portfolio.repository.ExperienceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExperienceService {

    private final ExperienceRepository experienceRepository;

    public List<ExperienceDTO> getAllExperience() {
        return experienceRepository.findAllByOrderByStartDateDesc()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    private ExperienceDTO convertToDTO(Experience experience) {
        return ExperienceDTO.builder()
                .id(experience.getId())
                .company(experience.getCompany())
                .position(experience.getPosition())
                .description(experience.getDescription())
                .startDate(experience.getStartDate())
                .endDate(experience.getEndDate())
                .achievements(experience.getAchievements())
                .technologies(experience.getTechnologies())
                .build();
    }
}
