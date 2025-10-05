package dev.isaacnjoroge.portfolio.dto;

import dev.isaacnjoroge.portfolio.model.ProjectStatus;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ProjectDTO {
    private Long id;
    private String title;
    private String description;
    private List<String> technologies;
    private ProjectStatus status;
    private String liveUrl;
    private String githubUrl;
}
