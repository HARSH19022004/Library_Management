package com.example.minor_project2.controller;


import com.example.minor_project2.services.TransactionService;
import com.example.minor_project2.dtos.ListTransactionDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.minor_project2.models.Transaction;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    TransactionService transactionService;

    @PostMapping("/issue")
    public String issueTxn(@RequestParam("student-id")Integer studentId, @RequestParam("book-id")Integer bookId){
        String txn= transactionService.issueTxn(studentId,bookId);
        return txn;
    }
    @PostMapping("/return")
    public String returnTxn(@RequestParam("student-id")Integer studentId, @RequestParam("book-id")Integer bookId){
        return transactionService.returnTxn(studentId,bookId);
    }

    @GetMapping("/all") //admin
    public List<Transaction> getTransactionsOfStudent(@RequestParam ListTransactionDTO listTransactionDTO){
        return null;
    }

    @GetMapping("") //student
    public List<Transaction> getTransactions(@RequestParam("startDate") Long startDate, @RequestParam("endDate")Long endDate){
        return null;
    }
}
