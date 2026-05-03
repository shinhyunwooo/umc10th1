package com.example.umc10th1.domain.mission.controller;

import com.example.umc10th1.domain.mission.dto.MissionResDTO;
import com.example.umc10th1.domain.mission.exception.code.MissionSuccessCode;
import com.example.umc10th1.domain.mission.service.RegionService;
import com.example.umc10th1.global.apiPayload.ApiResponse;
import com.example.umc10th1.global.apiPayload.code.BaseSuccessCode;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/regions")
public class RegionController {

    private final RegionService regionService;

    @GetMapping("/{regionId}/missions")
    public ApiResponse<List<MissionResDTO.MissionInfo>> getMissionsByRegion(
            @PathVariable Long regionId
    ) {
        BaseSuccessCode code = MissionSuccessCode.OK;
        return ApiResponse.onSuccess(code, regionService.getMissionsByRegion(regionId));
    }
}