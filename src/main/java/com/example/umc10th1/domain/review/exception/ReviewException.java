package com.example.umc10th1.domain.review.exception;

import com.example.umc10th1.global.apiPayload.code.BaseErrorCode;
import com.example.umc10th1.global.apiPayload.exception.ProjectException;
import lombok.Getter;

@Getter
public class ReviewException extends ProjectException {
    public ReviewException(BaseErrorCode errorCode) {
        super(errorCode);
    }
}