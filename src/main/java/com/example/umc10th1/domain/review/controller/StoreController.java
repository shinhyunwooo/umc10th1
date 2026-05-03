package com.example.umc10th1.domain.review.controller;

import com.example.umc10th1.domain.review.dto.ReviewReqDTO;
import com.example.umc10th1.domain.review.dto.ReviewResDTO;
import com.example.umc10th1.domain.review.exception.code.ReviewSuccessCode;
import com.example.umc10th1.domain.review.service.StoreService;
import com.example.umc10th1.global.apiPayload.ApiResponse;
import com.example.umc10th1.global.apiPayload.code.BaseSuccessCode;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/stores")
public class StoreController {

    private final StoreService storeService;

    @PostMapping("/{storeId}/reviews")
    public ApiResponse<ReviewResDTO.ReviewInfo> createReview(
            @PathVariable Long storeId,
            @RequestBody ReviewReqDTO.CreateReview dto
    ) {
        Long memberId = 1L;
        BaseSuccessCode code = ReviewSuccessCode.OK;
        return ApiResponse.onSuccess(code, storeService.createReview(memberId, storeId, dto));
    }
}