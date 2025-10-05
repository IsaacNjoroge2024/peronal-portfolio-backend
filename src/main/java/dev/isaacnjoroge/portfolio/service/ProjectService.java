package dev.isaacnjoroge.portfolio.service;

import dev.isaacnjoroge.portfolio.dto.ProjectDTO;
import dev.isaacnjoroge.portfolio.model.Project;
import dev.isaacnjoroge.portfolio.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public List<ProjectDTO> getAllProjects() {
        return projectRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    private ProjectDTO convertToDTO(Project project) {
        return ProjectDTO.builder()
                .id(project.getId())
                .title(project.getTitle())
                .description(project.getDescription())
                .technologies(project.getTechnologies())
                .status(project.getStatus())
                .liveUrl(project.getLiveUrl())
                .githubUrl(project.getGithubUrl())
                .build();
    }
}