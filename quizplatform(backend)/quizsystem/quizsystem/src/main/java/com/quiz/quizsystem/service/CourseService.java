
package com.quiz.quizsystem.service;

import java.util.List;

import com.quiz.quizsystem.dto.CourseCreationRequest;
import com.quiz.quizsystem.dto.CourseDataByCourseIdResponse;
import com.quiz.quizsystem.dto.CourseDataByStaffResponse;
import com.quiz.quizsystem.dto.CourseUpdateRequest;
import com.quiz.quizsystem.model.Course;

public interface CourseService {

    Course createCourse(CourseCreationRequest course);

    CourseDataByCourseIdResponse getCourseById(Long courseId);

    List<Course> getAllCourses();

    Course updateCourse(Long courseId, CourseUpdateRequest course);

    void deleteCourse(Long courseId);
    
    List<CourseDataByStaffResponse> getCoursesByManagerId(Long managerId);
}