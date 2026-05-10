package com.example.umc10th1.domain.member.controller;

import com.example.umc10th1.domain.member.dto.MemberResDTO;
import com.example.umc10th1.domain.member.exception.code.MemberSuccessCode;
import com.example.umc10th1.domain.member.service.MemberService;
import com.example.umc10th1.global.apiPayload.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/v1/users/me")
    public ApiResponse<MemberResDTO.GetInfo> getInfo(@RequestHeader("memberId") Long memberId) {
        return ApiResponse.onSuccess(MemberSuccessCode.OK, memberService.getInfo(memberId));
    }
}