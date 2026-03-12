package com.example.studentcrud.controller;

import com.example.studentcrud.model.Student;
import com.example.studentcrud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repository;

    // GET - View all students
    @GetMapping
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // POST - Add new student
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return repository.save(student);
    }

    // PUT - Update student
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student student) {
        student.setId(id);
        return repository.save(student);
    }

    // DELETE - Delete student
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable int id) {
        repository.deleteById(id);
    }
}