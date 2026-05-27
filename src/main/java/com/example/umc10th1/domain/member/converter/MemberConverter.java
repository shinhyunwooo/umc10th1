package com.example.umc10th1.domain.member.converter;

import com.example.umc10th1.domain.member.dto.MemberResDTO;
import com.example.umc10th1.domain.member.entity.Member;

public class MemberConverter {

    public static MemberResDTO.MyPageDto toMyPageDto(Member member) {
        return MemberResDTO.MyPageDto.builder()
                .memberId(member.getMemberId())
                .email(member.getEmail())
                .name(member.getName())
                .phoneNumber(member.getPhoneNumber())
                .profileUrl(member.getProfileUrl())
                .point(member.getPoint())
                .build();
    }
}