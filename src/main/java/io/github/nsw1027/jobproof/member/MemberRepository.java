package io.github.nsw1027.jobproof.member;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    // 이메일로 회원 찾기(로그인 할 때 사용)
    Optional<Member> findByEmail(String email);

    // 이 이메일로 가입한 회원이 있는지 확인(회원가입 중복 검사)
    boolean existsByEmail(String email);
}
