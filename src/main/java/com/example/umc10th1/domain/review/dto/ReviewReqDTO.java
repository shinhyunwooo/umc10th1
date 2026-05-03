package com.example.umc10th1.domain.review.dto;

import lombok.Getter;

import java.math.BigDecimal;

public class ReviewReqDTO {

    @Getter
    public static class CreateReview {
        private BigDecimal rating;
        private String content;
    }

}
