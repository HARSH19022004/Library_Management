package com.example.minor_project2.controller;

import com.example.minor_project2.dtos.CreateBookRequest;
import com.example.minor_project2.models.Book;
import com.example.minor_project2.services.BookService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/books")
public class BookController {

    private static final Logger logger = LoggerFactory.getLogger(BookController.class);

    @Autowired
    BookService bookService;

    @PostMapping("")
    public Book createBook(@Valid @RequestBody CreateBookRequest createBookRequest){

        logger.info("createBook : request recieved - {}",createBookRequest);
        return bookService.create(createBookRequest);
    }
    @GetMapping("/find-by-name")
    public List<Book> findBooks(@RequestParam("name") String name){
        return bookService.findByName(name);
    }
    @GetMapping("/find-by-genre")
    public List<Book> findBooksByGenre(@RequestParam("genre") String genre){
        return bookService.findByGenre(genre);
    }

    @GetMapping("/all")
    public List<Book> findBooks(){
        return bookService.findAll();
    }


}


