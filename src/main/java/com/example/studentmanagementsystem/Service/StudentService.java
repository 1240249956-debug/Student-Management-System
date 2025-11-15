package com.example.studentmanagementsystem.Service;

import com.example.studentmanagementsystem.Entity.Student;
import java.util.List;

public interface StudentService {
    Student addStudent(Student student);
    List<Student> listStudents();
    void deleteStudent(Long id);
}
