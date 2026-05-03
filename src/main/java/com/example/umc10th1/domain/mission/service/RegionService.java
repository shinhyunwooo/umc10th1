package com.example.umc10th1.domain.mission.service;

import com.example.umc10th1.domain.mission.dto.MissionResDTO;

import java.util.List;

public interface RegionService {

    List<MissionResDTO.MissionInfo> getMissionsByRegion(Long regionId);
}