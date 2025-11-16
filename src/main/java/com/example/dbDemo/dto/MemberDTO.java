package com.example.dbDemo.dto;

public class MemberDTO {
    private String memberId;
    private String memberDepartment;
    private String memberSalary;

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getMemberDepartment() {
        return memberDepartment;
    }

    public void setMemberDepartment(String memberDepartment) {
        this.memberDepartment = memberDepartment;
    }

    public String getMemberSalary() {
        return memberSalary;
    }

    public void setMemberSalary(String memberSalary) {
        this.memberSalary = memberSalary;
    }
}
