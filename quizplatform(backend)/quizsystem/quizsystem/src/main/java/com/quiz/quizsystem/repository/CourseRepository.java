
package com.quiz.quizsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.quiz.quizsystem.model.Course;
import com.quiz.quizsystem.model.User;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    boolean existsByCourseNameAndManagerId(String courseName,User managerId);
    List<Course> findByManagerId(User managerId);
}
