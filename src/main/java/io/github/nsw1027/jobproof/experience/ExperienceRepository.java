package io.github.nsw1027.jobproof.experience;

import io.github.nsw1027.jobproof.member.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {

    //이 회원이 저장한 공고 전부 가져오기(내 경험 목록 화면)
    List<Experience> findByMember(Member member);
}
