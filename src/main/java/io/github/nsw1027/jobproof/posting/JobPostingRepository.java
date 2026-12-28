package io.github.nsw1027.jobproof.posting;

import io.github.nsw1027.jobproof.member.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobPostingRepository extends JpaRepository<JobPosting, Long> {

    // 이 회원이 저장한 공고 전부 가져오기(내 공고 목록 화면)
    List<JobPosting> findByMember(Member member);
}
