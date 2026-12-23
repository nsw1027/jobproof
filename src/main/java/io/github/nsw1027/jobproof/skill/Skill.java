package io.github.nsw1027.jobproof.skill;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity                                                     //  DB 테이블과 연결
@Getter                                                     //  getter만 자동생성 setter는 안씀
@NoArgsConstructor(access = AccessLevel.PROTECTED)          //  JPA용 빈 생성자 밖에서 못 씀
public class Skill {

    @Id                                                     // 기본키(pk)
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // 번호 자동 증가
    private Long id;                                        // 기술 번호

    @Column(nullable = false, unique = true, length = 50)   //비워둘 수 없고 중복불가 최대 50자
    private String name;                    //기술 이름(java, spring, mysql ....

    public Skill(String name) {
        this.name = name;
    }
}
