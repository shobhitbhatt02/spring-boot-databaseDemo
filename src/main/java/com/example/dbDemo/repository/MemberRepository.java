package com.example.dbDemo.repository;

import com.example.dbDemo.entity.MemberData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository  extends JpaRepository<MemberData,Integer> {
}
