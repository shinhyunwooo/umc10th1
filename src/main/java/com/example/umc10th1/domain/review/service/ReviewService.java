package com.example.umc10th1.domain.review.service;

import com.example.umc10th1.domain.member.entity.Member;
import com.example.umc10th1.domain.member.exception.MemberException;
import com.example.umc10th1.domain.member.exception.code.MemberErrorCode;
import com.example.umc10th1.domain.member.repository.MemberRepository;
import com.example.umc10th1.domain.mission.entity.Mission;
import com.example.umc10th1.domain.mission.exception.MissionException;
import com.example.umc10th1.domain.mission.exception.code.MissionErrorCode;
import com.example.umc10th1.domain.mission.repository.MissionRepository;
import com.example.umc10th1.domain.review.converter.ReviewConverter;
import com.example.umc10th1.domain.review.dto.ReviewReqDTO;
import com.example.umc10th1.domain.review.dto.ReviewResDTO;
import com.example.umc10th1.domain.review.entity.Review;
import com.example.umc10th1.domain.review.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final MissionRepository missionRepository;
    private final MemberRepository memberRepository;

    @Transactional(readOnly = true)
    public ReviewResDTO.ReviewListDto getMyReviews(
            Long memberId,
            Long cursor,
            Float starCursor,
            Integer size,
            String sort
    ) {
        PageRequest pageRequest = PageRequest.of(0, size);
        Slice<Review> reviewSlice;

        switch (sort) {

            case "star_asc" -> {

                if (cursor == null) {
                    cursor = Long.MAX_VALUE;
                }

                if (starCursor == null) {
                    starCursor = -1f;
                }

                reviewSlice =
                        reviewRepository.findByMemberIdOrderByStarAsc(
                                memberId,
                                starCursor,
                                cursor,
                                pageRequest
                        );
            }

            case "star_desc" -> {

                if (cursor == null) {
                    cursor = Long.MAX_VALUE;
                }

                if (starCursor == null) {
                    starCursor = 6f;
                }

                reviewSlice =
                        reviewRepository.findByMemberIdOrderByStarDesc(
                                memberId,
                                starCursor,
                                cursor,
                                pageRequest
                        );
            }

            case "id" -> {

                if (cursor == null) {
                    cursor = Long.MAX_VALUE;
                }

                reviewSlice =
                        reviewRepository.findByMemberIdOrderByIdDesc(
                                memberId,
                                cursor,
                                pageRequest
                        );
            }

            default -> throw new IllegalArgumentException("지원하지 않는 정렬 방식입니다.");
        }

        return ReviewConverter.toReviewListDto(reviewSlice, sort);
    }

    @Transactional
    public ReviewResDTO.ReviewCreateResDTO createReview(
            Long missionId,
            ReviewReqDTO.ReviewCreateReqDTO request
    ) {
        Mission mission = missionRepository.findById(missionId)
                .orElseThrow(() -> new MissionException(MissionErrorCode.MISSION_NOT_FOUND));

        Member member = memberRepository.findById(request.userId())
                .orElseThrow(() -> new MemberException(MemberErrorCode.MEMBER_NOT_FOUND));

        Review review = ReviewConverter.toEntity(request, mission.getStore(), member);

        reviewRepository.save(review);

        return ReviewConverter.toReviewCreateResDTO(review, missionId);
    }
}