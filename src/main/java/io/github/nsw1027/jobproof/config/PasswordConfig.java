package io.github.nsw1027.jobproof.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration                                    // 이 클래스가 "설정 파일"이라고 스프링에 알림

public class PasswordConfig {

    @Bean                                       // 이 메서드가 돌려주는 객체를 스프링이 보관(Bean 등록)
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();     // 실제로 BCrypt 방식으로 해싱하는 구현체 (이미 다 만들어져 있음)
    }
}
