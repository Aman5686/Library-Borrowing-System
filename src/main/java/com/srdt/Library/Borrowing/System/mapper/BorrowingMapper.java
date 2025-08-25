package com.srdt.Library.Borrowing.System.mapper;

import com.srdt.Library.Borrowing.System.dto.BorrowingDTO;
import com.srdt.Library.Borrowing.System.entity.Borrowing;

import java.time.temporal.ChronoUnit;

public class BorrowingMapper {

    public static BorrowingDTO toDTO(Borrowing borrowing) {
        if (borrowing == null) return null;
        BorrowingDTO dto = new BorrowingDTO();
        dto.setId(borrowing.getId());
        dto.setMemberId(borrowing.getMember().getId());
        dto.setBookId(borrowing.getBook().getId());
        dto.setBorrowDate(borrowing.getBorrowDate());
        dto.setReturnDate(borrowing.getReturnDate());

        if (borrowing.getBorrowDate() != null && borrowing.getReturnDate() != null) {
            long days = ChronoUnit.DAYS.between(
                    borrowing.getBorrowDate(),
                    borrowing.getReturnDate()
            );
            dto.setDaysBorrowed(days);
        }
        return dto;
    }

    public static Borrowing toEntity(BorrowingDTO dto) {
        if (dto == null) return null;
        Borrowing borrowing = new Borrowing();
        borrowing.setId(dto.getId());
        borrowing.setBorrowDate(dto.getBorrowDate());
        borrowing.setReturnDate(dto.getReturnDate());
        return borrowing;
    }
}