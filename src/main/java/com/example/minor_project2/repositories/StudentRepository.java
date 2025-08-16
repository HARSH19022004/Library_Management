package com.example.minor_project2.repositories;

import com.example.minor_project2.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {

}
