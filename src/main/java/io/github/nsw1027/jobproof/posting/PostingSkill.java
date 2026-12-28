package io.github.nsw1027.jobproof.posting;

import io.github.nsw1027.jobproof.skill.Skill;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(uniqueConstraints = @UniqueConstraint(
        name = "uk_posting_skill",                      // 규칙 이름
        columnNames = {"job_posting_id", "skill_id"}))  // "같은 공고 + 같은 기술"은 한번만

public class PostingSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;                                    // 연결 번호

    @ManyToOne(fetch = FetchType.LAZY)                  // 공고 1개에 기술 여러 개, 필요할 때만
    @JoinColumn(name = "job_posting_id", nullable = false)
    private JobPosting jobPosting;                      // 어떤 공고인지

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;                                // 어떤 기술인지

    public PostingSkill(JobPosting jobPosting, Skill skill) {
        this.jobPosting = jobPosting;
        this.skill = skill;
    }
}
