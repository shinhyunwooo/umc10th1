package com.example.umc10th1.domain.review.repository;

import com.example.umc10th1.domain.review.entity.Review;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    @Query("""
            SELECT r
            FROM Review r
            WHERE r.user.id = :memberId
              AND (:cursor IS NULL OR r.reviewId < :cursor)
            ORDER BY r.reviewId DESC
            """)
    Slice<Review> findByMemberIdOrderByIdDesc(
            @Param("memberId") Long memberId,
            @Param("cursor") Long cursor,
            Pageable pageable
    );

    @Query("""
            SELECT r
            FROM Review r
            WHERE r.user.id = :memberId
              AND (
                    :starCursor IS NULL
                    OR r.star > :starCursor
                    OR (r.star = :starCursor AND r.reviewId > :cursor)
                  )
            ORDER BY r.star ASC, r.reviewId ASC
            """)
    Slice<Review> findByMemberIdOrderByStarAsc(
            @Param("memberId") Long memberId,
            @Param("starCursor") Float starCursor,
            @Param("cursor") Long cursor,
            Pageable pageable
    );

    @Query("""
            SELECT r
            FROM Review r
            WHERE r.user.id = :memberId
              AND (
                    :starCursor IS NULL
                    OR r.star < :starCursor
                    OR (r.star = :starCursor AND r.reviewId < :cursor)
                  )
            ORDER BY r.star DESC, r.reviewId DESC
            """)
    Slice<Review> findByMemberIdOrderByStarDesc(
            @Param("memberId") Long memberId,
            @Param("starCursor") Float starCursor,
            @Param("cursor") Long cursor,
            Pageable pageable
    );
}