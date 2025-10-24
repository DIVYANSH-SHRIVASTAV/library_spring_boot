package com.Library.library.controller;

import com.Library.library.service.TransactionService;
import com.Library.library.model.Transaction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    // Issue a book
    @PostMapping("/issue")
    public Transaction issueBook(@RequestBody Map<String, Integer> payload) {
        int memberId = payload.get("memberId");
        int bookId = payload.get("bookId");
        return transactionService.issueBook(memberId, bookId);
    }



    @PostMapping("/return")
    public Transaction returnBook(@RequestBody Map<String, Integer> payload) {
        int memberId = payload.get("member_id");
        int bookId = payload.get("book_id");
        return transactionService.returnBook(memberId, bookId);
    }


    // Get all transactions
    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionService.getAllTransactions();
    }

    // Get transactions by member
    @GetMapping("/member/{memberId}")
    public List<Transaction> getByMemberId(@PathVariable int memberId) {
        return transactionService.getTransactionsByMemberId(memberId);
    }
}
