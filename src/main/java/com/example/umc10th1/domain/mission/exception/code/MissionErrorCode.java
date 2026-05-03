package com.example.umc10th1.domain.mission.exception.code;


import com.example.umc10th1.global.apiPayload.code.BaseErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor

public enum MissionErrorCode implements BaseErrorCode {
    ;

    private final HttpStatus status;
    private final String code;
    private final String message;
}
