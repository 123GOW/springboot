package com.example.course_registration_system.service;

import com.example.course_registration_system.entity.Student;
import java.util.List;

public interface StudentService {

    Student registerStudent(Student student);

    List<Student> getAllStudents();
}
