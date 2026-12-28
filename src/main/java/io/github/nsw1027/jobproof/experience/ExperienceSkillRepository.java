package io.github.nsw1027.jobproof.experience;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperienceSkillRepository extends JpaRepository<ExperienceSkill, Long> {

    // 이 경험에 연결된 기술 전부 가져오기(예: JobProof 프로젝트 -> Java, Spring, MySQL)
    List<ExperienceSkill> findByExperience(Experience experience);
}
