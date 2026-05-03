package com.example.umc10th1.domain.mission.service;

import com.example.umc10th1.domain.mission.dto.MissionResDTO;

import java.util.List;

public interface MissionService {

    List<MissionResDTO.MissionInfo> getMissions(String status);

    void startMission(Long memberId, Long missionId);

    void completeMission(Long memberId, Long missionId);
}