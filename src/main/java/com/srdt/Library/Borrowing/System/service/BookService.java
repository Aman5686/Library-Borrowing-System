package com.srdt.Library.Borrowing.System.service;

import com.srdt.Library.Borrowing.System.dto.BookDTO;
import com.srdt.Library.Borrowing.System.entity.Book;
import com.srdt.Library.Borrowing.System.mapper.BookMapper;
import com.srdt.Library.Borrowing.System.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public BookDTO create(BookDTO dto) {
        Book book = BookMapper.toEntity(dto);
        return BookMapper.toDTO(repo.save(book));
    }

    public List<BookDTO> getAll() {
        return repo.findAll().stream().map(BookMapper::toDTO).collect(Collectors.toList());
    }

    public BookDTO getById(Long id) {
        return repo.findById(id).map(BookMapper::toDTO).orElse(null);
    }
}
