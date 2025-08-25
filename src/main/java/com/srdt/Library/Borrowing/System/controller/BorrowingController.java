package com.srdt.Library.Borrowing.System.controller;

import com.srdt.Library.Borrowing.System.dto.BorrowingDTO;
import com.srdt.Library.Borrowing.System.service.BorrowingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/borrowings")
public class BorrowingController {

    private final BorrowingService service;

    public BorrowingController(BorrowingService service) {
        this.service = service;
    }

    @PostMapping
    public BorrowingDTO borrowBook(@RequestBody BorrowingDTO dto) {
        return service.borrowBook(dto);
    }

    @GetMapping
    public List<BorrowingDTO> getAll() {
        return service.getAll();
    }
}
