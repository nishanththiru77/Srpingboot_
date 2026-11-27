package com.example.springjpa.Controller;

import com.example.springjpa.Model.Student;
import com.example.springjpa.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController
{
    @Autowired
    StudentService studentService;

    // GET - Retrieve all students
    @GetMapping("/Student")
    public List<Student> getStudents()
    {
        return studentService.getStudents();
    }

    // POST - Add a student
    @PostMapping("/student")
    public String addStudent(@RequestBody Student student)
    {
        return studentService.addStudent(student);
    }

    // PUT - Update a student
    @PutMapping("/student/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student student)
    {
        return studentService.updateStudent(id, student);
    }

    // DELETE - Delete a student
    @DeleteMapping("/student/{id}")
    public String deleteStudent(@PathVariable int id)
    {
        return studentService.deleteStudent(id);
    }
}