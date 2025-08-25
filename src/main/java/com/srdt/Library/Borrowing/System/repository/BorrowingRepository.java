package com.srdt.Library.Borrowing.System.repository;

import com.srdt.Library.Borrowing.System.entity.Borrowing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {
}
