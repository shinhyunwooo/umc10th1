package com.example.umc10th1.domain.member.dto;

import lombok.Builder;

public class MemberResDTO {

    @Builder
    public record JoinResultDto(
            Long memberId
    ) {}

    @Builder
    public record LoginResultDto(
            Long memberId,
            String email,
            String name,
            String accessToken
    ) {}

    @Builder
    public record MyPageDto(
            Long memberId,
            String email,
            String name,
            String phoneNumber,
            String profileUrl,
            Integer point
    ) {}
}