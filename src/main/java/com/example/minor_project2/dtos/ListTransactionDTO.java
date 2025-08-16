package com.example.minor_project2.dtos;

import com.example.minor_project2.models.TransactionStatus;
import com.example.minor_project2.models.TransactionType;

public class ListTransactionDTO {
    private Long startDate;
    private Long endDate;
    private Integer bookId;
    private Integer studentId;
    private TransactionStatus status;
    private TransactionType transactionType;
}
