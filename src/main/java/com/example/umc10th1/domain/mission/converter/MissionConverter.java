package com.example.umc10th1.domain.mission.converter;

import com.example.umc10th1.domain.member.entity.Member;
import com.example.umc10th1.domain.mission.dto.MissionResDTO;
import com.example.umc10th1.domain.mission.entity.Mission;
import com.example.umc10th1.domain.mission.entity.mapping.MemberMission;
import org.springframework.stereotype.Component;

@Component
public class MissionConverter {

    public MissionResDTO.MissionInfo toMissionInfo(Mission mission) {
        return MissionResDTO.MissionInfo.builder()
                .missionId(mission.getId())
                .title(mission.getTitle())
                .build();
    }

    public MemberMission toMemberMission(Member member, Mission mission) {
        return MemberMission.create(member, mission);
    }
}
