package com.example.springjpa.Service;

import com.example.springjpa.Model.Student;
import com.example.springjpa.Repository.Student_Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService
{
    @Autowired
    Student_Repo studentRepo;

    // GET
    public List<Student> getStudents()
    {
        return studentRepo.findAll();
    }

    // POST
    public String addStudent(Student student)
    {
        studentRepo.save(student);
        return "Added student successfully";
    }

    // PUT
    public String updateStudent(int id, Student student)
    {
        if(studentRepo.existsById(id))
        {
            student.setId(id);
            studentRepo.save(student);
            return "Student updated successfully";
        }
        else
        {
            return "Student not found";
        }
    }

    // DELETE
    public String deleteStudent(int id)
    {
        if(studentRepo.existsById(id))
        {
            studentRepo.deleteById(id);
            return "Student deleted successfully";
        }
        else
        {
            return "Student not found";
        }
    }
}