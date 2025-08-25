package com.srdt.Library.Borrowing.System.service;

import com.srdt.Library.Borrowing.System.dto.MemberDTO;
import com.srdt.Library.Borrowing.System.entity.Member;
import com.srdt.Library.Borrowing.System.mapper.MemberMapper;
import com.srdt.Library.Borrowing.System.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MemberService {

    private final MemberRepository repo;

    public MemberService(MemberRepository repo) {
        this.repo = repo;
    }

    public MemberDTO create(MemberDTO dto) {
        Member member = MemberMapper.toEntity(dto);
        return MemberMapper.toDTO(repo.save(member));
    }

    public List<MemberDTO> getAll() {
        return repo.findAll().stream().map(MemberMapper::toDTO).collect(Collectors.toList());
    }

    public MemberDTO getById(Long id) {
        return repo.findById(id).map(MemberMapper::toDTO).orElse(null);
    }
}