package io.github.nsw1027.jobproof.experience;

import io.github.nsw1027.jobproof.skill.Skill;   // 다른 패키지(skill)의 Skill을 쓰려고
import jakarta.persistence.*;                    // JPA 어노테이션 전부
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity                                              // DB 테이블(experience_skill)과 연결
@Getter                                              // getter만 자동 생성, setter는 안 만듦
@NoArgsConstructor(access = AccessLevel.PROTECTED)   // JPA용 빈 생성자, 밖에서 못 씀
@Table(uniqueConstraints = @UniqueConstraint(        // 두 칸을 묶어서 중복 금지 (칸 하나면 @Column(unique)로 충분)
        name = "uk_experience_skill",                // 규칙 이름. 중복 오류 났을 때 어떤 규칙인지 바로 알 수 있게
        columnNames = {"experience_id", "skill_id"}))  // "같은 경험 + 같은 기술" 조합은 한 번만
public class ExperienceSkill {

    @Id                                                  // 기본키(PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // 번호 자동 증가
    private Long id;                                     // 연결 번호

    @ManyToOne(fetch = FetchType.LAZY)                     // 경험 1개에 기술 여러 개가 연결됨. 경험 정보는 필요할 때만 불러옴
    @JoinColumn(name = "experience_id", nullable = false)  // DB에는 experience_id 칸으로 저장, 비울 수 없음
    private Experience experience;                         // 어떤 경험인지

    @ManyToOne(fetch = FetchType.LAZY)                     // 기술 1개도 여러 경험에 연결됨. 기술 정보는 필요할 때만 불러옴
    @JoinColumn(name = "skill_id", nullable = false)       // DB에는 skill_id 칸으로 저장, 비울 수 없음
    private Skill skill;                                   // 어떤 기술인지

    // 연결을 만들 때 쓰는 생성자: 경험과 기술을 받음
    public ExperienceSkill(Experience experience, Skill skill) {
        this.experience = experience;                      // 받은 경험 저장
        this.skill = skill;                                // 받은 기술 저장
    }
}