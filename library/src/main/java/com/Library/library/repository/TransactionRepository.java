package com.Library.library.repository;

import com.Library.library.model.Transaction;
import com.Library.library.model.Transaction.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

    List<Transaction> findByMemberId(int memberId);

    List<Transaction> findByBookId(int bookId);

    // Correct method to find a specific active transaction
    Optional<Transaction> findByMemberIdAndBookIdAndStatus(int memberId, int bookId, Status status);

}
