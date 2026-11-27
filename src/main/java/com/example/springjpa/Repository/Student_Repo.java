package com.example.springjpa.Repository;

import com.example.springjpa.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Student_Repo extends JpaRepository<Student, Integer>
{

}
