package com.example.umc10th1.domain.member.service;

import com.example.umc10th1.domain.member.dto.MemberResDTO;
import com.example.umc10th1.global.enums.MissionStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {

    MemberResDTO.GetMyInfo getMyInfo(Long memberId);

    Page<MemberResDTO.MyMission> getMyMissions(Long memberId, MissionStatus status, Pageable pageable);

    List<MemberResDTO.MyReview> getMyReviews(Long memberId);

    void setPreferences(Long memberId, List<Long> categoryIds);
}