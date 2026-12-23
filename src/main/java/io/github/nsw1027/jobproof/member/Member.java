package io.github.nsw1027.jobproof.member;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity                                                 // 이 클래스가 DB 테이블과 연결된다는 표시
@Getter                                          // 모든 필드의 getter 자동 생성(setter 밖에서 new Member()로 회원을 못만듬
@NoArgsConstructor(access = AccessLevel.PROTECTED)
//JPA가 쓰는 빈 생성자. protected라서 밖에서 new Member()로 빈 회원을 못만듬

public class Member {
    @Id                                         //기본키(PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY)  //번호를 찾아 mysql이 1,2,3.... 자동으로 매김
    private Long id;                            // 회원 번호

    @Column(nullable = false, unique = true, length = 100)  //비워 둘 수 없고, 중복 가입 불가 및 최대 100자
    private String email;                       // 로그인 할 때 쓰는 이메일

    @Column(nullable = false, length = 100)     //나중에 암호화 하면 60자 정도이기 때문에 넉넉하게 100자로 함
    private  String password;                   // 비밀번호

    @Column(nullable = false, length = 50)      // 비워 둘 수 없고, 최대 50자
    private String name;                        // 회원 이름

    @Column(nullable = false, updatable = false)            // 가입일은 한번 저장되면 바꿀 수 없게 함
    private LocalDateTime createdAt;            // 가입일 (DB에는 created_at으로 만들어짐)

    //회원을 만들 때 쓰는 생성자이며 -> 이메일, 비밀번호, 이름만 받고 가입일은 자동
    public Member(String email, String password, String name) {
        this.email = email;                     // 받은 이메일을 이 회원의 email에 저장
        this.password = password;               // 받은 비밀번호 저장
        this.name = name;                       // 받은 이름을 저장
        this.createdAt = LocalDateTime.now();   // 가입일은 지금 시간으로 자동 저장
    }
}
