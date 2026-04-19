package com.quiz.quizsystem.service;

import java.util.List;

import com.quiz.quizsystem.dto.CreateQuizRequest;
import com.quiz.quizsystem.dto.QuizUpdateById;
import com.quiz.quizsystem.model.Quiz;

public interface QuizService {

    Quiz createQuiz(CreateQuizRequest quiz);
    
    Quiz updateQuiz(Long quizId, QuizUpdateById quiz);

    boolean deleteQuiz(Long quizId);

    Quiz getQuizById(Long quizId);

    List<Quiz> getQuizzesByCourse(Long courseId);

    int calculateTotalMarks(Long quizId);

    Quiz publishQuiz(Long quizId);
    
    
}