package com.example.umc10th1.domain.member.dto;

import lombok.Builder;
import java.time.LocalDateTime;

public class MemberResDTO {
    @Builder
    public record GetInfo(
            String name,
            String profileUrl,
            String email,
            String phoneNumber,
            Integer point
    ) {}
    @Builder
    public record JoinResultDto(Long memberId, LocalDateTime createdAt) {}

    @Builder
    public record MyPageDto(
            String nickname,
            String profileUrl,
            String email,
            String phoneNumber,
            Integer point
    ) {}
}