package com.quiz.quizsystem.service;

import java.util.List;

import com.quiz.quizsystem.dto.UpdatePasswordRequest;
import com.quiz.quizsystem.model.Course;
import com.quiz.quizsystem.model.CourseEnroll;
import com.quiz.quizsystem.model.Student;

public interface StudentService {
	
	CourseEnroll enrollCourse(Long studentid,Long courseid);
	
	List<CourseEnroll> getAllCourseEnroll(Long studentid);
	
	Course getCourseByid(Long id);
	
	String updatePasswordStudent(UpdatePasswordRequest request);

    boolean existingEnroll(Student student, Course course);

}
