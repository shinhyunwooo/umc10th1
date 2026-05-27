package com.example.umc10th1.domain.member.service;

import com.example.umc10th1.domain.member.converter.MemberConverter;
import com.example.umc10th1.domain.member.dto.MemberReqDTO;
import com.example.umc10th1.domain.member.dto.MemberResDTO;
import com.example.umc10th1.domain.member.entity.Member;
import com.example.umc10th1.domain.member.repository.MemberRepository;
import com.example.umc10th1.global.security.AuthMember;
import com.example.umc10th1.global.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public MemberResDTO.JoinResultDto join(MemberReqDTO.JoinDto request) {

        if (memberRepository.existsByEmail(request.email())) {
            throw new RuntimeException("이미 가입된 이메일입니다.");
        }

        Member member = Member.builder()
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .name(request.name())
                .phoneNumber(request.phoneNumber())
                .role("ROLE_USER")
                .point(0)
                .build();

        Member savedMember = memberRepository.save(member);

        return MemberResDTO.JoinResultDto.builder()
                .memberId(savedMember.getMemberId())
                .build();
    }

    @Transactional(readOnly = true)
    public MemberResDTO.LoginResultDto login(MemberReqDTO.LoginDto request) {

        Member member = memberRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("존재하지 않는 회원입니다."));

        if (!passwordEncoder.matches(request.password(), member.getPassword())) {
            throw new RuntimeException("비밀번호가 일치하지 않습니다.");
        }

        String accessToken = jwtUtil.createAccessToken(new AuthMember(member));

        return MemberResDTO.LoginResultDto.builder()
                .memberId(member.getMemberId())
                .email(member.getEmail())
                .name(member.getName())
                .accessToken(accessToken)
                .build();
    }

    @Transactional(readOnly = true)
    public MemberResDTO.MyPageDto getMyPage(Member member) {
        return MemberConverter.toMyPageDto(member);
    }
}