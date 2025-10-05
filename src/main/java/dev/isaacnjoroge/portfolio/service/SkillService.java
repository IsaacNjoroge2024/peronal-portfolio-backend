package dev.isaacnjoroge.portfolio.service;

import dev.isaacnjoroge.portfolio.dto.SkillDTO;
import dev.isaacnjoroge.portfolio.model.Skill;
import dev.isaacnjoroge.portfolio.model.SkillCategory;
import dev.isaacnjoroge.portfolio.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SkillService {

    private final SkillRepository skillRepository;

    public Map<String, List<SkillDTO>> getSkillsByCategory() {
        return skillRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.groupingBy(skill -> skill.getCategory().name()));
    }

    private SkillDTO convertToDTO(Skill skill) {
        return SkillDTO.builder()
                .id(skill.getId())
                .name(skill.getName())
                .category(skill.getCategory())
                .proficiency(skill.getProficiency())
                .build();
    }
}