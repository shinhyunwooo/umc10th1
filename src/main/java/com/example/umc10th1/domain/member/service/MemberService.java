package com.example.umc10th1.domain.member.service;

import com.example.umc10th1.domain.member.converter.MemberConverter;
import com.example.umc10th1.domain.member.dto.MemberResDTO;
import com.example.umc10th1.domain.member.entity.Member;
import com.example.umc10th1.domain.member.exception.MemberException;
import com.example.umc10th1.domain.member.exception.code.MemberErrorCode;
import com.example.umc10th1.domain.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberResDTO.GetInfo getInfo(Long memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new MemberException(MemberErrorCode.MEMBER_NOT_FOUND));
        return MemberConverter.toGetInfo(member);
    }
}