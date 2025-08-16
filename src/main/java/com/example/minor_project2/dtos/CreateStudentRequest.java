package com.example.minor_project2.dtos;

import com.example.minor_project2.models.Department;
import com.example.minor_project2.models.Student;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class    CreateStudentRequest {
    @NotBlank
    private String name;

    @NotNull
    private Department department;

    @NotBlank
    private String rollNumber;

    @NotBlank
    private String email;

    private String country;
    @NotBlank
    private String username;
    @NotBlank
    private String password;

    public Student convertTo(){
        return Student.builder()
                .name(this.name)
                .email(this.email)
                .department(this.department)
                .country(this.country)
                .rollNumber(this.rollNumber)
                .build();
    }
}
