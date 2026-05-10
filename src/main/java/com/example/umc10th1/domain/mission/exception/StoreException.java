package com.example.umc10th1.domain.mission.exception;

import com.example.umc10th1.global.apiPayload.code.BaseErrorCode;
import com.example.umc10th1.global.apiPayload.exception.ProjectException;

public class StoreException extends ProjectException {
    public StoreException(BaseErrorCode code) {
        super(code);
    }
}