package com.srdt.Library.Borrowing.System.controller;

import com.srdt.Library.Borrowing.System.dto.BookDTO;
import com.srdt.Library.Borrowing.System.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public BookDTO create(@RequestBody BookDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<BookDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public BookDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }
}
