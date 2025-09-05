package com.reatapi.rest.api.rest;

import com.reatapi.rest.api.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private List<Student> theStudents;

    @PostConstruct
    public void loadData(){
        theStudents = new ArrayList<>();

        theStudents.add(new Student("Paul", "Brown"));
        theStudents.add(new Student("Joe", "Doe"));
        theStudents.add(new Student("Angela", "Swartz"));

    }
    @GetMapping("/students")
    public List<Student> getStudents(){
        return theStudents;
    }

    @GetMapping("/students/{studentId}")
    public Student getStudent(@PathVariable int studentId){

        if (studentId >= theStudents.size() || studentId < 0){
            throw new StudentNotFoundException("student id not found " + studentId);
        }
        return theStudents.get(studentId);


        }


}
