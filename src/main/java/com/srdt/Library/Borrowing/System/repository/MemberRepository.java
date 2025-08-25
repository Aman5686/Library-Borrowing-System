package com.srdt.Library.Borrowing.System.repository;

import com.srdt.Library.Borrowing.System.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
}
