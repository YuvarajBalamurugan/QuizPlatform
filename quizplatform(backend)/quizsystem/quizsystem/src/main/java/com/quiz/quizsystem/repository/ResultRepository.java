package com.quiz.quizsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quiz.quizsystem.model.Quiz;
import com.quiz.quizsystem.model.Result;
import com.quiz.quizsystem.model.User;

public interface ResultRepository extends JpaRepository<Result, Long> {

    List<Result> findByUserId(User userId);
    List<Result> findByQuizId(Quiz quizId);
    List<Result> findByQuizId_CourseId_ManagerId(User manager);
}