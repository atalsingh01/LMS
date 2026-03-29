package com.example.LibraryManagementApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/studnet")
public class StudentController {

    @Autowired
    StudentService service;

    @PostMapping
    public String addStudent(@RequestBody Student student) {
       return service.addStudent(student);
    }

    @GetMapping
    public Student getStudent(@RequestParam("id") int studentId) {
        return service.getStudent(studentId);
    }

    @GetMapping("/{id}")
    public Student getStudentByIdUsingPath(@PathVariable("id") int studentId) {
       return service.getById(studentId);
    }

    @DeleteMapping
    String deleteStudent(@RequestParam int id)
    {
        return service.deleteStudent;
    }

    @PutMapping
    String updateStudent(@RequestParam("id") int id, @RequestParam("age") int age)
    {
        service.updateStudent(id,age);
    }

    @GetMapping
    List<Student> getAllStudent()
    {
        return service.getAllStudents();
    }
    @GetMapping
    List<Student> getAllStudentByName(@RequestParam("name") String name )
    {
        return service.getAllStudentsByName();
    }

   @DeleteMapping
    String deleteStudentWithPartivularAge(int age)
    {
        return service.deleteStudentWithPartivularAge(age);
    }


}
