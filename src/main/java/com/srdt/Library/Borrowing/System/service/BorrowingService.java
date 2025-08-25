package com.srdt.Library.Borrowing.System.service;

import com.srdt.Library.Borrowing.System.dto.BorrowingDTO;
import com.srdt.Library.Borrowing.System.entity.Book;
import com.srdt.Library.Borrowing.System.entity.Borrowing;
import com.srdt.Library.Borrowing.System.entity.Member;
import com.srdt.Library.Borrowing.System.mapper.BorrowingMapper;
import com.srdt.Library.Borrowing.System.repository.BookRepository;
import com.srdt.Library.Borrowing.System.repository.BorrowingRepository;
import com.srdt.Library.Borrowing.System.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BorrowingService {

    private final BorrowingRepository repo;
    private final MemberRepository memberRepo;
    private final BookRepository bookRepo;

    public BorrowingService(BorrowingRepository repo, MemberRepository memberRepo, BookRepository bookRepo) {
        this.repo = repo;
        this.memberRepo = memberRepo;
        this.bookRepo = bookRepo;
    }

    public BorrowingDTO borrowBook(BorrowingDTO dto) {
        Borrowing borrowing = BorrowingMapper.toEntity(dto);

        Member member = memberRepo.findById(dto.getMemberId()).orElseThrow();
        Book book = bookRepo.findById(dto.getBookId()).orElseThrow();

        borrowing.setMember(member);
        borrowing.setBook(book);

        return BorrowingMapper.toDTO(repo.save(borrowing));
    }

    public List<BorrowingDTO> getAll() {
        return repo.findAll().stream().map(BorrowingMapper::toDTO).collect(Collectors.toList());
    }
}
