package com.example.umc10th1.domain.member.exception;

import com.example.umc10th1.global.apiPayload.code.BaseErrorCode;
import com.example.umc10th1.global.apiPayload.exception.ProjectException;

public class MemberException extends ProjectException {
    public MemberException(BaseErrorCode errorCode) {
        super(errorCode);
    }
}