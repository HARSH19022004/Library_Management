package com.example.minor_project2.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;
    private String name;

    @Enumerated(value =EnumType.STRING)
    private Department department;

    @Column(nullable = false ,unique = true)
    private String rollNumber;

    @Column(nullable = false ,unique = true)
    private String email;

    private String country;

    @CreationTimestamp
    private Date created_at;

    @UpdateTimestamp
    private Date updated_at;

//    @OneToMany(mappedBy = "student")
//    private List<Book> bookList;
}
