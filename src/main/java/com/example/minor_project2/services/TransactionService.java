package com.example.minor_project2.services;

import com.example.minor_project2.models.*;
import com.example.minor_project2.repositories.TransactionRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    @Value("${books.issue.max-allowed}")
    Integer maxAllowedBooks;

    @Value("${books.issue.duration}")
    Integer issuanceDaysThreshold;

    @Value("${books.fine.per-day}")
    Integer finePerDay;

    @Autowired
    private BookService bookService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private TransactionRepository transactionRepository;

    public TransactionService() {
        this.maxAllowedBooks = 3;
        this.finePerDay = 1;
        this.issuanceDaysThreshold = 15;
    }

    // -------------------- ISSUE TXN --------------------
    public String issueTxnUtil(Integer studentId, Integer bookId, Integer maxAllowedBooks) {
        Book book = bookService.findById(bookId);
        if (book == null || book.getStudent() != null) {
            throw new ValidationException("Book is not available to issue");
        }

        Long originalIssueCount = (book.getIssueCount() == null) ? 0 : book.getIssueCount();

        Student student = studentService.findById(studentId);
        if (student == null) {
            throw new ValidationException("Invalid student id");
        }

        List<Book> bookList = bookService.findBooksIssued(studentId);
        if (bookList != null && bookList.size() >= maxAllowedBooks) {
            throw new ValidationException("Student has already issued max allowed books");
        }

        Transaction transaction = new Transaction();
        transaction.setTransactionType(TransactionType.ISSUE);
        transaction.setTransactionStatus(TransactionStatus.PENDING);
        transaction.setExternalTxnId(UUID.randomUUID().toString());
        transaction.setBook(book);
        transaction.setStudent(student);

        transaction = transactionRepository.save(transaction);

        try {
            book.setIsAvailable(false);
            book.setStudent(student);
            book.setIssueCount(originalIssueCount + 1);
            bookService.create(book);

            transaction.setTransactionStatus(TransactionStatus.SUCCESS);
        } catch (Exception e) {
            book.setStudent(null);
            book.setIsAvailable(true);
            book.setIssueCount(originalIssueCount);
            bookService.create(book);

            transaction.setTransactionStatus(TransactionStatus.FAILED);
        } finally {
            transactionRepository.save(transaction);
        }

        return transaction.getExternalTxnId();
    }

    public String issueTxn(Integer studentId, Integer bookId) {
        return issueTxnUtil(studentId, bookId, maxAllowedBooks);
    }

    // -------------------- RETURN TXN --------------------
    public String returnTxn(Integer studentId, Integer bookId) {
        Book book = bookService.findById(bookId);
        if (book == null) {
            throw new ValidationException("Invalid book id");
        }

        Student student = studentService.findById(studentId);
        if (student == null) {
            throw new ValidationException("Invalid student id");
        }

        // Reload book with its student reference (avoids LazyInitialization issues)
        if (book.getStudent() == null || !book.getStudent().getId().equals(studentId)) {
            throw new ValidationException("Book is not issued to the relevant student");
        }

        Transaction transaction = Transaction.builder()
                .transactionType(TransactionType.RETURN)
                .transactionStatus(TransactionStatus.PENDING)
                .externalTxnId(UUID.randomUUID().toString())
                .book(book)
                .fine(calculateFine(book, student))
                .student(student)
                .build();

        try {
            book.setStudent(null);
            book.setIsAvailable(true);
            bookService.create(book);

            transaction.setTransactionStatus(TransactionStatus.SUCCESS);
        } catch (Exception e) {
            book.setStudent(student);
            book.setIsAvailable(false);
            bookService.create(book);

            transaction.setTransactionStatus(TransactionStatus.FAILED);
        } finally {
            transactionRepository.save(transaction);
        }

        return transaction.getExternalTxnId();
    }

    // -------------------- FINE CALCULATION --------------------
    public Long calculateFine(Book book, Student student) {
        Transaction issueTxn = transactionRepository.findTopByStudentAndBookAndTransactionTypeOrderByIdDesc(
                student, book, TransactionType.ISSUE
        );

        if (issueTxn == null) return 0L;

        Long daysPassed = ChronoUnit.DAYS.between(issueTxn.getCreatedAt().toInstant(), new Date().toInstant());
        if (daysPassed <= issuanceDaysThreshold) {
            return 0L;
        }
        return (daysPassed - issuanceDaysThreshold) * finePerDay;
    }

    // -------------------- UTILITY --------------------
    public List<String> convertToLowerCase(List<String> cities) {
        return cities.stream().map(String::toLowerCase).collect(Collectors.toList());
    }
}
