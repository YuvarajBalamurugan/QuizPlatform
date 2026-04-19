package com.quiz.quizsystem.service;

import java.util.List;

import com.quiz.quizsystem.model.Question;
import com.quiz.quizsystem.dto.*;

public interface QuestionService {

    Question addQuestion(CreateQuestionRequest question);

    Question updateQuestion(Long questionId, UpdateQuestionRequest question);

    void deleteQuestion(Long questionId);

    List<Question> getQuestionsByQuiz(Long quizId);

    List<Question> getQuestionsByQuizAndDifficulty(Long quizId, String difficulty);

}