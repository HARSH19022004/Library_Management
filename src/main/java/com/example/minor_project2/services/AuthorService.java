package com.example.minor_project2.services;

import com.example.minor_project2.models.Author;
import com.example.minor_project2.repositories.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {

    @Autowired
    AuthorRepository authorRepository;

    public Author getOrCreate(Author author){
        Author authorFromDb=this.authorRepository.findByEmail(author.getEmail());
        if(authorFromDb==null){
            return this.authorRepository.save(author);
        }
        return authorFromDb;
    }
}
