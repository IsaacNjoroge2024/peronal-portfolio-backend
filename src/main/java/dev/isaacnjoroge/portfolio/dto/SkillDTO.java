package dev.isaacnjoroge.portfolio.dto;

import dev.isaacnjoroge.portfolio.model.SkillCategory;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SkillDTO {
    private Long id;
    private String name;
    private SkillCategory category;
    private Integer proficiency;
}