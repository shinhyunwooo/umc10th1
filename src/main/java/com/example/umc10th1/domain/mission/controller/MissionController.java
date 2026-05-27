package com.example.umc10th1.domain.mission.controller;

import com.example.umc10th1.domain.mission.dto.MissionResDTO;
import com.example.umc10th1.domain.mission.exception.code.MissionSuccessCode;
import com.example.umc10th1.domain.mission.service.MissionService;
import com.example.umc10th1.global.apiPayload.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/missions")
@RequiredArgsConstructor
public class MissionController {

    private final MissionService missionService;

    @GetMapping("/me/missions")
    public ApiResponse<MissionResDTO.MissionListDto> getMyMissions(
            @RequestHeader("memberId") Long memberId,
            @RequestParam(name = "status", defaultValue = "CHALLENGING") String status,
            @RequestParam(name = "page", defaultValue = "0") Integer page
    ) {
        return ApiResponse.onSuccess(
                MissionSuccessCode.OK,
                missionService.getMyMissions(memberId, status, page)
        );
    }
}