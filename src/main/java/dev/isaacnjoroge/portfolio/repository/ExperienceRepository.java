package dev.isaacnjoroge.portfolio.repository;

import dev.isaacnjoroge.portfolio.model.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {
    List<Experience> findAllByOrderByStartDateDesc();
}