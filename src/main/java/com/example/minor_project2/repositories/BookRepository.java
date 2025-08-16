package com.example.minor_project2.repositories;

import com.example.minor_project2.models.Book;
import com.example.minor_project2.models.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book,Integer> {

//    @Query(value="select * from books where student_id=?1" ,nativeQuery = true)
    List<Book> findByStudentId(Integer studentId);

    List<Book> findByName(String name);

    List<Book> findByGenre(Genre genre);
}
