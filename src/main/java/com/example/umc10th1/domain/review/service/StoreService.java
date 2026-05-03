package com.example.umc10th1.domain.review.service;

import com.example.umc10th1.domain.review.dto.ReviewReqDTO;
import com.example.umc10th1.domain.review.dto.ReviewResDTO;

public interface StoreService {

    ReviewResDTO.ReviewInfo createReview(Long memberId, Long storeId, ReviewReqDTO.CreateReview dto);
}