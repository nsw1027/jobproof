package io.github.nsw1027.jobproof.experience;

import io.github.nsw1027.jobproof.member.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {

    // 회원이 등록한 경험 목록 조회
    List<Experience> findByMember(Member member);
}
