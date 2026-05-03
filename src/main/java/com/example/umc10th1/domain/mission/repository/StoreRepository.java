package com.example.umc10th1.domain.mission.repository;

import com.example.umc10th1.domain.mission.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreRepository extends JpaRepository<Store, Long> {
}