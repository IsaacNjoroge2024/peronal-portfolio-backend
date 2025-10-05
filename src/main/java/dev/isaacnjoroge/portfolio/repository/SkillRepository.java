package dev.isaacnjoroge.portfolio.repository;

import dev.isaacnjoroge.portfolio.model.Skill;
import dev.isaacnjoroge.portfolio.model.SkillCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SkillRepository extends JpaRepository<Skill, Long> {
    List<Skill> findByCategoryOrderByProficiencyDesc(SkillCategory category);
}