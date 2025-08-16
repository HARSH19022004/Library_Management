package com.example.minor_project2.controller;

import com.example.minor_project2.dtos.CreateStudentRequest;
import com.example.minor_project2.models.Student;
import com.example.minor_project2.services.StudentService;
import com.example.minor_project2.models.User;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

//    private static Logger logger = (Logger) LoggerFactory.getLogger(StudentController.class);
    @Autowired
    StudentService studentService;

    @PostMapping("")
    public Student createStudent(@Valid @RequestBody CreateStudentRequest createStudentRequest) {
//        logger.info("createStudent : request recieved - {}");
        return studentService.create(createStudentRequest);

    }

    @GetMapping("/{studentId}")
    public Student getStudent(@PathVariable("studentId") Integer studentId){
        return studentService.findById(studentId);
    }
    @GetMapping("/details")
    public Student getStudent2(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user= (User)authentication.getPrincipal();
        Integer studentId =user.getId();

        return studentService.findById(user.getSourceEntityId());
    }
}
