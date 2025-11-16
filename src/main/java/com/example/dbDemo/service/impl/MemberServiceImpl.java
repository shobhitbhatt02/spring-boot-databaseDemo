package com.example.dbDemo.service.impl;

import com.example.dbDemo.dto.MemberDTO;
import com.example.dbDemo.entity.MemberData;
import com.example.dbDemo.repository.MemberRepository;
import com.example.dbDemo.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MemberRepository memberRepository;

    @Override
    public String addMember(MemberDTO memberDTO) {
        MemberData memberData = new MemberData();
        memberData.setMemberDepartment(memberDTO.getMemberDepartment());
        memberData.setMemberId(memberDTO.getMemberId());
        memberData.setMemberSalary(memberDTO.getMemberSalary());
        memberRepository.save(memberData);
        return "success";
    }
}
