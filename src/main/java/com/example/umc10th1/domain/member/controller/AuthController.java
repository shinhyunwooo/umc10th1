package com.example.umc10th1.domain.member.controller;

import com.example.umc10th1.domain.member.dto.MemberReqDTO;
import com.example.umc10th1.domain.member.dto.MemberResDTO;
import com.example.umc10th1.domain.member.exception.code.MemberSuccessCode;
import com.example.umc10th1.domain.member.service.AuthService;
import com.example.umc10th1.global.apiPayload.ApiResponse;
import com.example.umc10th1.global.apiPayload.code.BaseSuccessCode;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ApiResponse<MemberResDTO.GetMyInfo> signup(
            @RequestBody MemberReqDTO.Signup dto
    ) {
        BaseSuccessCode code = MemberSuccessCode.OK;
        return ApiResponse.onSuccess(code, authService.signup(dto));
    }

    @PostMapping("/login")
    public ApiResponse<MemberResDTO.Login> login(
            @RequestBody MemberReqDTO.Login dto
    ) {
        BaseSuccessCode code = MemberSuccessCode.OK;
        return ApiResponse.onSuccess(code, authService.login(dto));
    }
}