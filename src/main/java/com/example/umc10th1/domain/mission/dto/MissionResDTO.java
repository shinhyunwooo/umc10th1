package com.example.umc10th1.domain.mission.dto;

import lombok.Builder;
import lombok.Getter;

public class MissionResDTO {

    @Getter
    @Builder

    public static class MissionInfo {
        private Long missionId;
        private String title;
        private String status;
    }
}
