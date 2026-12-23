package io.github.nsw1027.jobproof.skill;

import jakarta.persistence.*;       // @Entity, @Id, @Column, @ManyToOne 등 JPA 어노테이션 전부
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity                         // 이 클래스가 DB 테이블(skill_alias)과 연결된다는 표시
@Getter                         // getter만 자동 생성, setter는 안 만듦(아무 데서나 값을 못 바꾸게)
@NoArgsConstructor(access = AccessLevel.PROTECTED)  // JPA가 쓰는 빈 생성자. protected라서 밖에서 new SkillAlias()로 빈 별칭을 못 만듦
public class SkillAlias {

    @Id                                      // 기본키(PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // 번호를 MySQL이 1, 2, 3… 자동으로 매김
    private Long id;                         // 별칭 번호

    @Column(nullable = false, unique = true, length = 50)   // 비워 둘 수 없음 + 같은 별칭 두 번 불가 + 최대 50자
    private String alias;                   // 공고에 나오는 다른 이름 (스프링, 자바, Spring Boot 등)

    @ManyToOne(fetch = FetchType.LAZY)      // 기술 1개가 별칭 여러 개를 가짐. 기술 정보는 필요할 때만 불러옴
    @JoinColumn(name = "skill_id", nullable = false)    // DB에는 skill_id 칸으로 저장. 가리키는 기술 없는 별칭은 불가
    private Skill skill;                     // 이 별칭이 가리키는 표준 기술 (예: "스프링" → Spring)

    // 별칭을 만들 때 쓰는 생성자: 별칭 글자와 가리킬 기술을 받음
    public SkillAlias(String alias, Skill skill) {
        this.alias = alias;                 // 받은 별칭을 이 객체의 alias에 저장
        this.skill = skill;                  // 받은 기술을 이 객체의 skill에 저장
    }

}
