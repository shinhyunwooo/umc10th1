package com.example.umc10th1.domain.member.converter;

import com.example.umc10th1.domain.member.dto.MemberReqDTO;
import com.example.umc10th1.domain.member.dto.MemberResDTO;
import com.example.umc10th1.domain.member.entity.Member;
import org.springframework.stereotype.Component;

@Component

public class MemberConverter {
    public Member toMember(MemberReqDTO.Signup dto) {
        return Member.builder()
                .email(dto.getEmail())
                .name(dto.getName())
                .gender(dto.getGender())
                .birthDate(dto.getBirthDate())
                .address(dto.getAddress())
                .socialType("LOCAL")
                .socialUid(dto.getEmail()) // 임시
                .point(0)
                .build();
    }

    public MemberResDTO.GetMyInfo toGetMyInfo(Member member) {
        return MemberResDTO.GetMyInfo.builder()
                .memberId(member.getId())
                .email(member.getEmail())
                .name(member.getName())
                .point(member.getPoint())
                .build();
    }

    public MemberResDTO.Login toLogin(Member member) {
        return MemberResDTO.Login.builder()
                .memberId(member.getId())
                .email(member.getEmail())
                .name(member.getName())
                .build();
    }
}
