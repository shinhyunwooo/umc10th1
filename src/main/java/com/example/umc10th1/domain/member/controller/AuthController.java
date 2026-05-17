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
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@Tag(name = "Auth", description = "로그인 및 회원가입 API")
public class AuthController {

    private final MemberService memberService;

    @PostMapping("/sign-up")
    @Operation(summary = "회원가입 API", description = "새로운 사용자를 등록합니다.")
    public ApiResponse<MemberResDTO.JoinResultDto> join(
            @RequestBody @Valid MemberReqDTO.JoinDto request
    ) {
        return ApiResponse.onSuccess(MemberSuccessCode.OK, memberService.join(request));
    }

    @PostMapping(value = "/login", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    @Operation(
            summary = "로그인 API",
            description = "Spring Security가 처리하는 폼 로그인입니다. email과 password를 form-data 형식으로 전달합니다."
    )
    public void login(
            @RequestParam("email") String email,
            @RequestParam("password") String password
    ) {
        throw new IllegalStateException("이 메서드는 Spring Security가 처리하므로 직접 호출되지 않습니다.");
    }
}