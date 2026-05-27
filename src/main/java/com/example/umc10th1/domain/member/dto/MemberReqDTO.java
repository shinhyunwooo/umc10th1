package com.example.umc10th1.domain.member.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

public class MemberReqDTO {

    @Getter
    public static class RequestBody {
        private String stringTest;
        private Long longTest;
    }

    public record JoinDto(
            @NotBlank(message = "이메일은 필수입니다.")
            @Email(message = "올바른 이메일 형식이어야 합니다.")
            String email,

            @NotBlank(message = "비밀번호는 필수입니다.")
            String password,

            @NotBlank(message = "이름은 필수입니다.")
            String name,

            String phoneNumber,
            String gender,
            String address
    ) {}

    public record LoginDto(
            @NotBlank(message = "이메일은 필수입니다.")
            @Email(message = "올바른 이메일 형식이어야 합니다.")
            String email,

            @NotBlank(message = "비밀번호는 필수입니다.")
            String password
    ) {}
}