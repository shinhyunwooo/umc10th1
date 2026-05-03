package com.example.umc10th1.domain.review.service.impl;

import com.example.umc10th1.domain.member.entity.Member;
import com.example.umc10th1.domain.member.repository.MemberRepository;
import com.example.umc10th1.domain.mission.entity.Store;
import com.example.umc10th1.domain.mission.repository.StoreRepository;
import com.example.umc10th1.domain.review.converter.ReviewConverter;
import com.example.umc10th1.domain.review.dto.ReviewReqDTO;
import com.example.umc10th1.domain.review.dto.ReviewResDTO;
import com.example.umc10th1.domain.review.entity.Review;
import com.example.umc10th1.domain.review.repository.ReviewRepository;
import com.example.umc10th1.domain.review.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StoreServiceImpl implements StoreService {

    private final ReviewRepository reviewRepository;
    private final MemberRepository memberRepository;
    private final StoreRepository storeRepository;

    private final ReviewConverter reviewConverter;

    @Override
    @Transactional
    public ReviewResDTO.ReviewInfo createReview(Long memberId, Long storeId, ReviewReqDTO.CreateReview dto) {

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("회원 없음"));

        Store store = storeRepository.findById(storeId)
                .orElseThrow(() -> new RuntimeException("가게 없음"));

        Review review = reviewConverter.toEntity(member, store, dto);

        Review saved = reviewRepository.save(review);

        return reviewConverter.toReviewInfo(saved);
    }
}