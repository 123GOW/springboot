package com.example.course_registration_system.service;

import com.example.course_registration_system.entity.Course;
import java.util.List;

public interface CourseService {

    Course addCourse(Course course);

    List<Course> getAllCourses();
}
