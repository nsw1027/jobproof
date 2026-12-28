package io.github.nsw1027.jobproof.skill;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SkillAliasRepository extends JpaRepository<SkillAlias, Long> {

    // 별칭으로 찾기(예: "자바"로 SkillAlias 찾기 -> 연결된 Skill은 Java)
    Optional<SkillAlias> findByAlias(String alias);
}
