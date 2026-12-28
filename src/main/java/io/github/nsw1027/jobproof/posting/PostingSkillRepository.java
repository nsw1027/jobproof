package io.github.nsw1027.jobproof.posting;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostingSkillRepository extends JpaRepository<PostingSkill, Long> {

    // 이 공고가 요구하는 기술 전부 가져오기(예: 카카오 공고 -> Java, Spring, Docker)
    List<PostingSkill> findByJobPosting(JobPosting jobPosting);
}
