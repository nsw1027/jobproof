package io.github.nsw1027.jobproof.member;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter                         //Controller에서 form.getEmail() 처럼 값을 꺼내려고
@Setter                         //화면에서 보낸 값을 Spring이 넣어 줄 때 필요

// @ToString, @Data는 쓰지 않음 → 원래 비밀번호가 로그에 찍힐 수 있음
public class MemberJoinForm {

    @NotBlank(message = "이메일을 입력해 주세요.")         //빈 값과 공백 막는 것
    @Email(message = "이메일 형식이 올바르지 않습니다.")      //이메일 형식 검사
    @Size(max = 100, message = "이메일은 100자 이하로 입력해 주세요.")   //Member의 email 길이(100)와 맞춤
    private String email;

    @NotBlank(message = "비밀번호를 입력해 주세요.")
    @Size(min = 8, max = 20, message = "비밀번호는 8~20자로 입력해 주세요.")
    //프로젝트 입력 정책 (BCrypt는 글자 수가 아니라 72바이트 제한)
    private String password;

    @NotBlank(message = "이름을 입력해 주세요.")
    @Size(max = 50, message = "이름은 50자 이하로 입력해 주세요.")   //Member의 name 길이와 맞춤
    private String name;
}
