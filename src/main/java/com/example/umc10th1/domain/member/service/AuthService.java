package com.example.umc10th1.domain.member.service;

import com.example.umc10th1.domain.member.dto.MemberReqDTO;
import com.example.umc10th1.domain.member.dto.MemberResDTO;

public interface AuthService {

    MemberResDTO.GetMyInfo signup(MemberReqDTO.Signup dto);

    MemberResDTO.Login login(MemberReqDTO.Login dto);
}