package com.example.umc10th1.domain.mission.repository;

import com.example.umc10th1.domain.mission.entity.mapping.MemberMission;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberMissionRepository extends JpaRepository<MemberMission, Long> {

    Page<MemberMission> findAllByMemberMemberIdAndIsComplete(
            Long memberId,
            Boolean isComplete,
            Pageable pageable
    );
}