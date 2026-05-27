package com.example.umc10th1.domain.home.dto;

import lombok.Builder;
import java.util.List;

public class HomeResDTO {
    @Builder
    public record HomeMissionListDto(
            List<HomeMissionDto> missionList,
            Integer listSize,
            Integer totalPage,
            Long totalElements,
            Boolean isFirst,
            Boolean isLast
    ) {}

    @Builder
    public record HomeMissionDto(
            Long missionId,
            String storeName,
            String category,
            String conditional,
            Integer rewardPoint,
            Integer dDay
    ) {}
}