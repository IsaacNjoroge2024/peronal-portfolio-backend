package dev.isaacnjoroge.portfolio.controller;

import dev.isaacnjoroge.portfolio.dto.ExperienceDTO;
import dev.isaacnjoroge.portfolio.dto.ProjectDTO;
import dev.isaacnjoroge.portfolio.dto.SkillDTO;
import dev.isaacnjoroge.portfolio.service.ExperienceService;
import dev.isaacnjoroge.portfolio.service.ProjectService;
import dev.isaacnjoroge.portfolio.service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "https://isaacnjoroge.dev"})
public class PortfolioController {

    private final ProjectService projectService;
    private final SkillService skillService;
    private final ExperienceService experienceService;

    @GetMapping("/projects")
    public ResponseEntity<List<ProjectDTO>> getProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @GetMapping("/skills")
    public ResponseEntity<Map<String, List<SkillDTO>>> getSkills() {
        return ResponseEntity.ok(skillService.getSkillsByCategory());
    }

    @GetMapping("/experience")
    public ResponseEntity<List<ExperienceDTO>> getExperience() {
        return ResponseEntity.ok(experienceService.getAllExperience());
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP"));
    }
}