package com.example.umc10th1.domain.review.converter;

import com.example.umc10th1.domain.member.entity.Member;
import com.example.umc10th1.domain.mission.entity.Store;
import com.example.umc10th1.domain.review.dto.ReviewReqDTO;
import com.example.umc10th1.domain.review.dto.ReviewResDTO;
import com.example.umc10th1.domain.review.entity.Review;
import org.springframework.stereotype.Component;

@Component

public class ReviewConverter {
    public Review toEntity(Member member, Store store, ReviewReqDTO.CreateReview dto) {
        return Review.create(
                member,
                store,
                dto.getRating(),
                dto.getContent()
        );
    }

    public ReviewResDTO.ReviewInfo toReviewInfo(Review review) {
        return ReviewResDTO.ReviewInfo.builder()
                .reviewId(review.getId())
                .content(review.getContent())
                .rating(review.getRating().intValue())
                .build();
    }
}
