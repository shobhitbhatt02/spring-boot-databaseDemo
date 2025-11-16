package com.example.dbDemo.controller;

import com.example.dbDemo.dto.MemberDTO;
import com.example.dbDemo.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DbDemoController {
    @Autowired
    private MemberService memberService;

    @PostMapping("/addMember")
    public String addMember(@RequestBody MemberDTO memberDTO){
        memberService.addMember(memberDTO);
        return "success";
    }


}
