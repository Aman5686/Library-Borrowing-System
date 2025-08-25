package com.srdt.Library.Borrowing.System.repository;

import com.srdt.Library.Borrowing.System.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}
