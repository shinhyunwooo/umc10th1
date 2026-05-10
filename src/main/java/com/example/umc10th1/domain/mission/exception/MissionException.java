package com.example.umc10th1.domain.mission.exception;

import com.example.umc10th1.domain.mission.exception.code.MissionErrorCode;
import com.example.umc10th1.global.apiPayload.exception.ProjectException;
import lombok.Getter;

@Getter
public class MissionException extends ProjectException {
    public MissionException(MissionErrorCode errorCode) {
        super(errorCode);
    }
}