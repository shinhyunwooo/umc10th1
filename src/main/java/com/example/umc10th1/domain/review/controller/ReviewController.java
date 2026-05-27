package com.example.umc10th1.domain.review.controller;

import com.example.umc10th1.domain.review.dto.ReviewReqDTO;
import com.example.umc10th1.domain.review.dto.ReviewResDTO;
import com.example.umc10th1.domain.review.exception.code.ReviewErrorCode;
import com.example.umc10th1.domain.review.exception.code.ReviewSuccessCode;
import com.example.umc10th1.domain.review.service.ReviewService;
import com.example.umc10th1.global.apiPayload.ApiResponse;
import com.example.umc10th1.global.apiPayload.exception.ProjectException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/{missionId}")
    public ApiResponse<ReviewResDTO.ReviewCreateResDTO> createReview(
            @PathVariable("missionId") Long missionId,
            @RequestBody @Valid ReviewReqDTO.ReviewCreateReqDTO request
    ) {
        return ApiResponse.onSuccess(
                ReviewSuccessCode.CREATED,
                reviewService.createReview(missionId, request)
        );
    }

    @GetMapping("/my")
    public ApiResponse<ReviewResDTO.ReviewListDto> getMyReviews(
            @RequestHeader("memberId") Long memberId,
            @RequestParam(name = "cursor", required = false) Long cursor,
            @RequestParam(name = "starCursor", required = false) Float starCursor,
            @RequestParam(name = "size", defaultValue = "10") Integer size,
            @RequestParam(name = "sort", defaultValue = "id") String sort
    ) {
        return ApiResponse.onSuccess(
                ReviewSuccessCode.OK,
                reviewService.getMyReviews(memberId, cursor, starCursor, size, sort)
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<String> handleValidationException(MethodArgumentNotValidException e) {
        String errorMessage = e.getBindingResult().getFieldError().getDefaultMessage();
        return ApiResponse.onFailure(ReviewErrorCode.BAD_REQUEST, errorMessage);
    }

    @ExceptionHandler(ProjectException.class)
    public ApiResponse<Object> handleProjectException(ProjectException e) {
        return ApiResponse.onFailure(e.getErrorCode(), null);
    }
}