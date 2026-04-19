package com.quiz.quizsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.quiz.quizsystem.model.Course;
import com.quiz.quizsystem.model.CourseEnroll;
import com.quiz.quizsystem.model.Student;

@Repository
public interface EnrollRepository extends JpaRepository<CourseEnroll, Long> {
	
	CourseEnroll findByCourseidAndStudentid(Course courseid,Student studentid);
	
	List<CourseEnroll> findAllCourseEnrollByStudentid(Student studentid);
	
	

}