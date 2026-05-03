package com.example.umc10th1.domain.mission.repository;

import com.example.umc10th1.domain.mission.entity.Region;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegionRepository extends JpaRepository<Region, Long> {
}