package com.Library.library.service;

import com.Library.library.model.Book;
import com.Library.library.model.Transaction;
import com.Library.library.model.Transaction.Status;
import com.Library.library.repository.BookRepository;
import com.Library.library.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private BookRepository bookRepository;

    public Transaction issueBook(int memberId, int bookId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getAvailableCopies() <= 0) {
            throw new RuntimeException("Book not available for issue.");
        }

        // Decrease available copies
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        // Create and save transaction
        Transaction transaction = new Transaction();
        transaction.setMemberId(memberId);
        transaction.setBookId(bookId);
        transaction.setIssueDate(LocalDate.now());
        transaction.setDueDate(LocalDate.now().plusDays(14));
        transaction.setStatus(Status.ISSUED);

        return transactionRepository.save(transaction);
    }

    public Transaction returnBook(int memberId, int bookId) {
        Transaction transaction = transactionRepository.findByMemberIdAndBookIdAndStatus(memberId, bookId, Status.ISSUED)
                .orElseThrow(() -> new RuntimeException("Active transaction not found"));

        if (transaction.getReturnDate() != null || transaction.getStatus() != Status.ISSUED) {
            throw new RuntimeException("Invalid transaction for return.");
        }

        // Set return details
        transaction.setReturnDate(LocalDate.now());
        transaction.setStatus(Status.RETURNED);

        // Increase available copies
        Book book = bookRepository.findById(transaction.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public List<Transaction> getTransactionsByMemberId(int memberId) {
        return transactionRepository.findByMemberId(memberId);
    }
}
