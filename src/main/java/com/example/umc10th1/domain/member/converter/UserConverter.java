package com.example.umc10th1.domain.member.converter;

import com.example.umc10th1.domain.member.dto.MemberResDTO;
import com.example.umc10th1.domain.member.entity.Member;
import com.example.umc10th1.domain.mission.entity.mapping.MemberMission;
import com.example.umc10th1.domain.review.entity.Review;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class UserConverter {

    public MemberResDTO.GetMyInfo toMyInfo(Member member) {
        return MemberResDTO.GetMyInfo.builder()
                .memberId(member.getId())
                .email(member.getEmail())
                .name(member.getName())
                .point(member.getPoint())
                .build();
    }

    public MemberResDTO.MyMission toMyMission(MemberMission mm) {
        return MemberResDTO.MyMission.builder()
                .missionId(mm.getMission().getId())
                .status(mm.getStatus().name())
                .build();
    }

    public MemberResDTO.MyReview toMyReview(Review review) {
        return MemberResDTO.MyReview.builder()
                .reviewId(review.getId())
                .content(review.getContent())
                .rating(BigDecimal.valueOf(review.getRating().intValue()))
                .build();
    }
}