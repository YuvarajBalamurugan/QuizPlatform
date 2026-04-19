package com.quiz.quizsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.quiz.quizsystem.model.Course;
import com.quiz.quizsystem.model.Quiz;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {

 List<Quiz> findByCourseId(Course courseId);
    
    
}