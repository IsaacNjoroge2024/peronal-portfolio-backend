package dev.isaacnjoroge.portfolio.service;

import dev.isaacnjoroge.portfolio.dto.SkillDTO;
import dev.isaacnjoroge.portfolio.model.Skill;
import dev.isaacnjoroge.portfolio.model.SkillCategory;
import dev.isaacnjoroge.portfolio.repository.SkillRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SkillServiceTest {

    @Mock
    private SkillRepository skillRepository;

    @InjectMocks
    private SkillService skillService;

    @Test
    void getSkillsByCategory_ShouldGroupSkillsByCategory() {
        Skill skill1 = Skill.builder()
                .id(1L)
                .name("Java")
                .category(SkillCategory.BACKEND)
                .proficiency(90)
                .build();

        Skill skill2 = Skill.builder()
                .id(2L)
                .name("React")
                .category(SkillCategory.FRONTEND)
                .proficiency(85)
                .build();

        when(skillRepository.findAll()).thenReturn(Arrays.asList(skill1, skill2));

        Map<String, List<SkillDTO>> result = skillService.getSkillsByCategory();

        assertEquals(2, result.size());
        assertTrue(result.containsKey("BACKEND"));
        assertTrue(result.containsKey("FRONTEND"));

        List<SkillDTO> backendSkills = result.get("BACKEND");
        assertEquals(1, backendSkills.size());
        assertEquals("Java", backendSkills.getFirst().getName());
        assertEquals(90, backendSkills.getFirst().getProficiency());
    }
}