package io.github.nsw1027.jobproof.member;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service                              //비즈니스 로직 담당 클래스라고 스프링에 알림(Bean 등록)
@RequiredArgsConstructor              //final 필드를 받는 생성자를 Lombok이 자동으로 만들어줌 -> 생성자 주입

public class MemberService {

    private final MemberRepository memberRepository;        //회원 저장 및 조회용
    private final PasswordEncoder passwordEncoder;
    //PasswordConfig에서 등록한 Bean을 주입받음(인터페이스 타입으로)

    @Transactional      //메서드 안의 DB 작업을 하나로 묶음(RuntimeException이 나면 기본으로 전부 되돌림)
    public Long join(String email, String password, String name) {

        //1. 이메일 중복 확인: 이미 있으면 가입 막기(DB의 UNIQUE는 동시 요청 대비 최종 방어선으로 그대로 유지)
        if (memberRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("이미 가입된 이메일입니다.");    //RuntimeException 계열 → 롤백 대상
        }

        //2. 비밀번호 해싱: 원래 비밀번호는 저장하지 않음
        String encodedPassword = passwordEncoder.encode(password);

        //3. 해싱된 비밀번호로 회원 객체 생성 후 저장
        Member member = new Member(email, encodedPassword, name);
        Member savedMember = memberRepository.save(member);

        return savedMember.getId();         //엔티티 대신 회원 번호만 돌려줌(나중에 Controller에서 사용)
    }
}
