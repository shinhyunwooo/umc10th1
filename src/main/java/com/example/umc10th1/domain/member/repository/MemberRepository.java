package com.example.umc10th1.domain.member.repository;

import com.example.umc10th1.domain.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}