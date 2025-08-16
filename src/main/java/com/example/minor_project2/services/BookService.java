package com.example.minor_project2.services;

import com.example.minor_project2.dtos.CreateBookRequest;
import com.example.minor_project2.models.Author;
import com.example.minor_project2.models.Book;
import com.example.minor_project2.models.Genre;
import com.example.minor_project2.repositories.BookCacheRepository;
import com.example.minor_project2.repositories.BookRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;

    @Autowired
    AuthorService authorService;

    @Autowired
    BookCacheRepository bookCacheRepository;

    public Book create(@Valid CreateBookRequest createBookRequest) {
        Book book = createBookRequest.convertToBook();
        Author author =book.getAuthor();// till this we have name,country and email

        author =this.authorService.getOrCreate( author);
        book.setAuthor(author);
        this.bookCacheRepository.create(book);
        return this.bookRepository.save(book);
    }
    public Book create(Book book){
        Author author =book.getAuthor();// till this we have name,country and email
        if(author!=null && author.getId()==null){
            author =this.authorService.getOrCreate( author);
            book.setAuthor(author);
        }
        return this.bookRepository.save(book);
    }

    public Book findById(Integer bookId) {
        Book book =this.bookCacheRepository.get(bookId);
        if(book==null){
            book =this.bookRepository.findById(bookId).orElse(null);
            this.bookCacheRepository.create(book);
        }
        return book;
    }

    public List<Book> findBooksIssued(Integer studentId){
        return this.bookRepository.findByStudentId(studentId);
    }

    public List<Book> findByName(String name) {
        return this.bookRepository.findByName(name);
    }
    public List<Book> findByGenre(String genre){
        return this.bookRepository.findByGenre(Genre.valueOf(genre));
    }

    public List<Book> findAll() {
        return this.bookRepository.findAll();
    }
}
