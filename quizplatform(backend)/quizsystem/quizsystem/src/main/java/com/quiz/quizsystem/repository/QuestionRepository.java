package com.quiz.quizsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.quiz.quizsystem.model.Question;
import com.quiz.quizsystem.model.Quiz;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByQuizId(Quiz quizId);

    List<Question> findByQuizIdAndDifficultyLevel(Quiz quizId, String difficulty);

    Question findFirstByQuizIdAndDifficultyLevelOrderByQuestionIdAsc(Quiz quizId, String difficulty);
}