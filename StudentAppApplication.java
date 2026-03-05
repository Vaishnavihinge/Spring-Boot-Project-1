package com.example.studentapp;

import com.example.studentapp.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StudentAppApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(StudentAppApplication.class, args);
        Student s1 = context.getBean(Student.class);
        System.out.println(s1);
    }
}
