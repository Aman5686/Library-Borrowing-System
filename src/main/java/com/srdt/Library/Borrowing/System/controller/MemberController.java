package com.srdt.Library.Borrowing.System.controller;

import com.srdt.Library.Borrowing.System.dto.MemberDTO;
import com.srdt.Library.Borrowing.System.service.MemberService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @PostMapping
    public MemberDTO create(@RequestBody MemberDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<MemberDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public MemberDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }
}
