package io.github.nsw1027.jobproof.experience;

import io.github.nsw1027.jobproof.member.Member;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity                                             // DB 테이블과 연결
@Getter                                             // getter만 자동 생성, setter는 안 만듦
@NoArgsConstructor(access = AccessLevel.PROTECTED)  // JPA용 빈 생성자, 밖에서 못 씀
public class Experience {
    @Id                                             // 기본키(PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // 번호 자동 증가
    private  Long id;                               // 경험 번호

    @ManyToOne(fetch = FetchType.LAZY)              // 회원 1명이 경험 여러개 회원 정보는 필요할 때만 부름
    @JoinColumn(name = "member_id", nullable = false)   //DB에는 member_id 칸으로 저장, 주인 없는 경험 불가
    private Member member;                          // 이 경험을 등록한 회원

    @Enumerated(EnumType.STRING)                    //enum을 DB에 글자("CAREER")로 저장
    @Column(nullable = false, columnDefinition = "varchar(20)")  // MySQL enum 말고 일반 글자 칸으로 만듦
    private ExperienceType type;                    //경험 종류

    @Column(nullable = false, length = 100)         //필수
    private String title;                           //경험 이름(과정명,자격증명 등)

    @Column(length = 100)                           //nullable 생략 = 비워도 됨
    private String organization;                    //기관명

    private LocalDate startDate;                    //시작일

    private LocalDate endDate;                      //종료일(자격증은 취득일, 진행 중이면 비우기)

    @Column(columnDefinition = "TEXT")              //긴 글이라 varchar(255) 대신 TEXT 타입
    private String description;                     //상세 내용

    // 경험을 만들 때 쓰는 생성자
    public Experience(Member member, ExperienceType type, String title, String organization,
                      LocalDate startDate, LocalDate endDate, String description) {
        this.member = member;
        this.type = type;
        this.title = title;
        this.organization = organization;
        this.startDate = startDate;
        this.endDate = endDate;
        this.description = description;
    }

}
