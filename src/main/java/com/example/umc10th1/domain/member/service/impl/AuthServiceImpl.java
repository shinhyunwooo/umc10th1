package com.example.umc10th1.domain.member.service.impl;

import com.example.umc10th1.domain.member.converter.MemberConverter;
import com.example.umc10th1.domain.member.dto.MemberReqDTO;
import com.example.umc10th1.domain.member.dto.MemberResDTO;
import com.example.umc10th1.domain.member.entity.Member;
import com.example.umc10th1.domain.member.repository.MemberRepository;
import com.example.umc10th1.domain.member.service.AuthService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthServiceImpl implements AuthService {

    private final MemberRepository memberRepository;
    private final MemberConverter memberConverter;

    @Override
    @Transactional
    public MemberResDTO.GetMyInfo signup(MemberReqDTO.Signup dto) {

        Member member = memberConverter.toMember(dto);

        Member savedMember = memberRepository.save(member);

        return memberConverter.toGetMyInfo(savedMember);
    }

    @Override
    public MemberResDTO.Login login(MemberReqDTO.Login dto) {

        Member member = memberRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("회원이 존재하지 않습니다."));

        return memberConverter.toLogin(member);
    }
}