package com.example.minor_project2.services;

import com.example.minor_project2.dtos.CreateStudentRequest;
import com.example.minor_project2.models.Student;
import com.example.minor_project2.repositories.StudentCacheRepository;
import com.example.minor_project2.repositories.StudentRepository;
import com.example.minor_project2.models.User;
import com.example.minor_project2.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;
    @Autowired
    UserService userService;

    @Autowired
    UserRepository userRepository;

    @Autowired
    StudentCacheRepository studentCacheRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    public Student create(CreateStudentRequest createStudentRequest){

        Student student =createStudentRequest.convertTo();
        student=  this.studentRepository.save(student);
        this.studentCacheRepository.create(student);

        User user =new User();
        user.setUsername(createStudentRequest.getUsername());
        user.setPassword(passwordEncoder.encode(createStudentRequest.getPassword()));
        user.setSourceEntityId(student.getId());
        user.setAuthorities("STUDENT");
        userRepository.save(user);
        return student;

    }

    public Student findById(Integer studentId) {

        Student student =this.studentCacheRepository.get(studentId);


        if(student==null){
            student= this.studentRepository.findById(studentId).orElse(null);
            this.studentCacheRepository.create(student);
        }
        return student;
    }
}
