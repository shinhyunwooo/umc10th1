package com.example.umc10th1.domain.member.controller;

import com.example.umc10th1.domain.member.dto.MemberResDTO;
import com.example.umc10th1.domain.member.exception.code.MemberSuccessCode;
import com.example.umc10th1.global.apiPayload.ApiResponse;
import com.example.umc10th1.global.apiPayload.code.BaseSuccessCode;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")

public class MemberController {

    @PostMapping("/v1/users/me")
    public ApiResponse<MemberResDTO.GetInfo> toGetInfo() {
        BaseSuccessCode code = MemberSuccessCode.OK;

        MemberResDTO.GetInfo response = MemberResDTO.GetInfo.builder()
                .name("nickname012")
                .profileUrl("https://example.com/profile.png")
                .email("dlapdlf@naver.com")
                .phoneNumber(null)
                .point(2500)
                .build();

        return ApiResponse.onSuccess(code, response);
    }
}
