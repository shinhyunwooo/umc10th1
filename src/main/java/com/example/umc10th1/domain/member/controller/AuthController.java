package com.example.umc10th1.domain.member.controller;

import com.example.umc10th1.domain.member.dto.MemberReqDTO;
import com.example.umc10th1.domain.member.dto.MemberResDTO;
import com.example.umc10th1.domain.member.exception.code.MemberSuccessCode;
import com.example.umc10th1.domain.member.service.MemberService;
import com.example.umc10th1.global.apiPayload.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@Tag(name = "Auth", description = "JWT 회원가입 및 로그인 API")
public class AuthController {

    private final MemberService memberService;

    @PostMapping("/sign-up")
    @Operation(summary = "회원가입 API", description = "회원가입 후 비밀번호는 BCrypt로 암호화되어 저장됩니다.")
    public ApiResponse<MemberResDTO.JoinResultDto> join(
            @RequestBody @Valid MemberReqDTO.JoinDto request
    ) {
        return ApiResponse.onSuccess(
                MemberSuccessCode.OK,
                memberService.join(request)
        );
    }

    @PostMapping("/login")
    @Operation(summary = "JWT 로그인 API", description = "이메일과 비밀번호 검증 후 JWT accessToken을 발급합니다.")
    public ApiResponse<MemberResDTO.LoginResultDto> login(
            @RequestBody @Valid MemberReqDTO.LoginDto request
    ) {
        return ApiResponse.onSuccess(
                MemberSuccessCode.OK,
                memberService.login(request)
        );
    }
}