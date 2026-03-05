package com.example.studentapp.repository;

import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {
    public String getStudentData(){
        return "Student Data from Repository";
    }
}
