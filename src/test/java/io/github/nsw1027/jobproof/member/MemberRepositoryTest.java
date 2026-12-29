package io.github.nsw1027.jobproof.member;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest                                     // JPA 테스트 모드 (끝나면 데이터 자동 롤백)
public class MemberRepositoryTest {
    @Autowired                                  // Spring이 만든 Repository 가져오기
    MemberRepository memberRepository;

    @Test
    @DisplayName("회원을 저장하고 이메일로 찾을 수 있다")
    void saveAndFindByEmail() {
        //given: 회원 1명 준비
        Member member = new Member("test@test.com", "1234", "남상우");

        //when: 저장하고 이메일로 찾기
        memberRepository.save(member);
        Optional<Member> result = memberRepository.findByEmail("test@test.com");

        //then: 찾은 회원의 이름이 "남상우"여야 함
        assertThat(result).isPresent();             // 상자가 비어 있지 않아야 함
        assertThat(result.get().getName()).isEqualTo("남상우");
    }

    @Test
    @DisplayName("가입한 이메일이면 existsByEmail이 true를 반환한다")
    void existsByEmail() {

        //given
        memberRepository.save(new Member("test@test.com", "1234", "남상우"));

        //when & then
        assertThat(memberRepository.existsByEmail("test@test.com")).isTrue();       // 있는 이메일
        assertThat(memberRepository.existsByEmail("none@test.com")).isFalse();      // 없는 이메일
    }

    @Test
    @DisplayName("같은 이메일로 두 번 저장하면 예외가 난다")
    void duplicateEmail() {

        //given: 첫 번째 회원 저장
        memberRepository.saveAndFlush(new Member("test@test.com", "1234", "남상우"));

        //when & then: 같은 이메일로 또 저장하면 예외가 나야 함(UNIQUE 덕분)
        assertThatThrownBy(() ->
                memberRepository.saveAndFlush(new Member(
                        "test@test.com", "5678", "홍길동"))
        ).isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    @DisplayName("없는 이메일로 찾으면 빈 Optional을 반환한다")
    void findByEmailNotFound() {

        //given: 아무 회원도 저장하지 않음

        //when: 없는 이메일로 찾기
        Optional<Member> result = memberRepository.findByEmail("none@test.com");

        //then: 상자가 비어 있어야 한다
        assertThat(result).isEmpty();
    }
}
