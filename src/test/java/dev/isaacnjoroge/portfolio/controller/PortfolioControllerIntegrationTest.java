package dev.isaacnjoroge.portfolio.controller;

import dev.isaacnjoroge.portfolio.dto.ProjectDTO;
import dev.isaacnjoroge.portfolio.model.ProjectStatus;
import dev.isaacnjoroge.portfolio.service.ExperienceService;
import dev.isaacnjoroge.portfolio.service.ProjectService;
import dev.isaacnjoroge.portfolio.service.SkillService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PortfolioController.class)
class PortfolioControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProjectService projectService;

    @MockBean
    private SkillService skillService;

    @MockBean
    private ExperienceService experienceService;

    @Test
    void getProjects_ShouldReturnProjectList() throws Exception {
        ProjectDTO project = ProjectDTO.builder()
                .id(1L)
                .title("Test Project")
                .description("Test Description")
                .technologies(Arrays.asList("Java", "Spring"))
                .status(ProjectStatus.COMPLETED)
                .build();

        when(projectService.getAllProjects()).thenReturn(Collections.singletonList(project));

        mockMvc.perform(get("/api/v1/projects"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Test Project"));
    }

    @Test
    void getSkills_ShouldReturnSkillsByCategory() throws Exception {
        when(skillService.getSkillsByCategory()).thenReturn(Map.of("BACKEND", Collections.emptyList()));

        mockMvc.perform(get("/api/v1/skills"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.BACKEND").isArray());
    }

    @Test
    void health_ShouldReturnOk() throws Exception {
        mockMvc.perform(get("/api/v1/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
}