package com.srdt.Library.Borrowing.System.mapper;

import com.srdt.Library.Borrowing.System.dto.MemberDTO;
import com.srdt.Library.Borrowing.System.entity.Member;

public class MemberMapper {

    public static MemberDTO toDTO(Member member) {
        if (member == null) return null;
        MemberDTO dto = new MemberDTO();
        dto.setId(member.getId());
        dto.setName(member.getName());
        dto.setEmail(member.getEmail());
        return dto;
    }

    public static Member toEntity(MemberDTO dto) {
        if (dto == null) return null;
        Member member = new Member();
        member.setId(dto.getId());
        member.setName(dto.getName());
        member.setEmail(dto.getEmail());
        return member;
    }
}