package io.github.nsw1027.jobproof.posting;

import io.github.nsw1027.jobproof.member.Member;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)    // JPA용 기본 생성자, 외부에서 함부로 만드는 것 방지
public class JobPosting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;                                // 공고 번호

    @ManyToOne(fetch = FetchType.LAZY)              // 회원 1명이 공고 여러 개 (다대일)
    @JoinColumn(name = "member_id", nullable = false)   // DB에 저장될 칸 이름
    private Member member;                          // 이 공고를 저장한 회원

    @Column(nullable = false, length = 100)         // 필수
    private String company;                         // 회사명

    @Column(nullable = false, length = 100)         // 필수
    private String title;                           // 공고 제목(모집 분야)

    @Column(nullable = false, columnDefinition = "TEXT")    // 필수, 공고 원문은 길어서 TEXT
    private String content;                         // 공고 원문(나중에 기술을 다시 추출할 수 있게 저장)

    @Column(nullable = false, updatable = false)            // JPA가 UPDATE할 때 이 컬럼은 제외
    private LocalDateTime createdAt;                // 저장한 날짜

    //공고를 저장할 때 쓰는 생성자 -> 회원, 회사명, 제목, 원문만 받고 저장일은 자동
    public JobPosting(Member member, String company, String title, String content) {
        this.member = member;
        this.company = company;
        this.title = title;
        this.content = content;
        this.createdAt = LocalDateTime.now();       // 저장일은 지금 시간으로 자동
    }


}
