package io.github.nsw1027.jobproof.member;

import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest                            //스프링 전체를 띄우는 테스트 (Service, PasswordEncoder Bean까지 띄움)
@Transactional                              //테스트 끝나면 DB 작업을 롤백 -> 테스트끼리 데이터가 안 섞임
public class MemberServiceTest {

    @Autowired
    MemberService memberService;            //이번에 테스트할 대상

    @Autowired
    MemberRepository memberRepository;      //저장된 회원을 다시 꺼내 보려고 씀

    @Autowired
    PasswordEncoder passwordEncoder;        //저장된 해시값이 맞는지 matches로 확인하려고 씀

    @Autowired
    EntityManager entityManager;            // 1차 캐시를 비우고 DB에서 다시 읽기 위해서 씀

    @Test
    @DisplayName("회원가입하면 비밀번호가 해싱되어 저장된다")
    void joinHashesPassword() {

        //given & when: 비밀번호 "1234"로 가입
        Long memberId = memberService.join("test@test.com", "1234", "홍길동");

        //저장한 객체를 재사용하지 않고 DB에서 다시 조회하기 위해 초기화
        entityManager.flush();     //아직 DB에 안 보낸 변경이 있으면 먼저 반영
        entityManager.clear();     //1차 캐시를 비움 → 아래 findById가 DB에서 다시 읽음

        //then: 이메일과 이름은 그대로, 비밀번호는 원래 값과 달라야하며 matches로 확인하면 true
        Member savedMember = memberRepository.findById(memberId).orElseThrow();
        assertThat(savedMember.getEmail()).isEqualTo("test@test.com");
        assertThat(savedMember.getName()).isEqualTo("홍길동");
        assertThat(savedMember.getPassword()).isNotEqualTo("1234");             //원래 비밀번호가 그대로 저장되지 않음
        assertThat(passwordEncoder.matches("1234", savedMember.getPassword())).isTrue(); //맞는 비밀번호 → true
    }

    @Test
    @DisplayName("틀린 비밀번호는 저장된 해시값과 일치하지 않는다")
    void wrongPasswordDoesNotMatch() {

        //given: "1234"로 가입
        Long memberId = memberService.join("test@test.com", "1234", "홍길동");
        Member savedMember = memberRepository.findById(memberId).orElseThrow();

        //when & then: 다른 비밀번호로 확인하면 false
        assertThat(passwordEncoder.matches("wrong1234",
                savedMember.getPassword())).isFalse(); //틀린 비밀번호 → false
    }

    @Test
    @DisplayName("이미 가입된 이메일로 가입하면 예외가 난다")
    void duplicateEmail() {

        //given: 먼저 한 명 가입
        memberService.join("test@test.com", "1234", "홍길동");

        //when & then: 같은 이메일로 또 가입하면 Service에서 막아야 함
        assertThatThrownBy(() -> memberService.join("test@test.com", "5678", "홍길순"))
                .isInstanceOf(IllegalArgumentException.class)   //MemberService에서 던지는 예외
                .hasMessage("이미 가입된 이메일입니다.");      //MemberService의 메시지와 똑같이
    }
}
