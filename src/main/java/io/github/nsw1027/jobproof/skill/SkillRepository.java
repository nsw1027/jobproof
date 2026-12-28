package io.github.nsw1027.jobproof.skill;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SkillRepository extends JpaRepository<Skill, Long> {

    // 기술 이름으로 찾기(예: "Java"로 Skill 찾기)
    Optional<Skill> findByName(String name);
}
