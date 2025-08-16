package com.example.minor_project2.repositories;

import com.example.minor_project2.models.Book;
import com.example.minor_project2.models.Student;
import com.example.minor_project2.models.Transaction;
import com.example.minor_project2.models.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction,Integer> {

    Transaction findTopByStudentAndBookAndTransactionTypeOrderByIdDesc(Student student , Book book, TransactionType transactionType);

}
