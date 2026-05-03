package com.example.umc10th1.domain.review.dto;

import lombok.Builder;
import lombok.Getter;

public class ReviewResDTO {

    @Getter
    @Builder

    public static class ReviewInfo {
        private Long reviewId;
        private Integer rating;
        private String content;
    }
}
