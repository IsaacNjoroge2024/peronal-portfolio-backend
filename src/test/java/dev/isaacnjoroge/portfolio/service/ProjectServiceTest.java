package dev.isaacnjoroge.portfolio.service;

import dev.isaacnjoroge.portfolio.dto.ProjectDTO;
import dev.isaacnjoroge.portfolio.model.Project;
import dev.isaacnjoroge.portfolio.model.ProjectStatus;
import dev.isaacnjoroge.portfolio.repository.ProjectRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private ProjectService projectService;

    @Test
    void getAllProjects_ShouldReturnProjectDTOs_WhenProjectsExist() {
        Project project1 = Project.builder()
                .id(1L)
                .title("Project 1")
                .description("Description 1")
                .technologies(Arrays.asList("Java", "Spring"))
                .status(ProjectStatus.COMPLETED)
                .liveUrl("https://example.com")
                .githubUrl("https://github.com/user/repo")
                .createdAt(LocalDateTime.now())
                .build();

        Project project2 = Project.builder()
                .id(2L)
                .title("Project 2")
                .description("Description 2")
                .technologies(Arrays.asList("React", "TypeScript"))
                .status(ProjectStatus.COMING_SOON)
                .createdAt(LocalDateTime.now().minusDays(1))
                .build();

        when(projectRepository.findAllByOrderByCreatedAtDesc()).thenReturn(Arrays.asList(project1, project2));

        List<ProjectDTO> result = projectService.getAllProjects();

        assertEquals(2, result.size());

        ProjectDTO dto1 = result.getFirst();
        assertEquals(1L, dto1.getId());
        assertEquals("Project 1", dto1.getTitle());
        assertEquals("Description 1", dto1.getDescription());
        assertEquals(Arrays.asList("Java", "Spring"), dto1.getTechnologies());
        assertEquals(ProjectStatus.COMPLETED, dto1.getStatus());
        assertEquals("https://example.com", dto1.getLiveUrl());
        assertEquals("https://github.com/user/repo", dto1.getGithubUrl());
    }
}