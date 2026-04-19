package com.quiz.quizsystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.quiz.quizsystem.dto.CreateQuestionRequest;
import com.quiz.quizsystem.dto.UpdateQuestionRequest;
import com.quiz.quizsystem.exception.QuestionNotFoundException;
import com.quiz.quizsystem.exception.QuizNotFoundException;
import com.quiz.quizsystem.model.Question;
import com.quiz.quizsystem.model.Quiz;
import com.quiz.quizsystem.repository.QuestionRepository;
import com.quiz.quizsystem.repository.QuizRepository;


@Service
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;

    private final QuizRepository quizRepository;
    
    public QuestionServiceImpl(QuestionRepository questionRepository,QuizRepository quizRepository) {
        this.questionRepository = questionRepository;
        this.quizRepository=quizRepository;
    }

    @Override
    public Question addQuestion(CreateQuestionRequest question) {
     
        
        Quiz quiz = quizRepository.findById(question.getQuizId()).orElseThrow(() -> new QuizNotFoundException("Quiz not found"));
        
        Question obj3 = new Question(question.getQuestionText(), question.getCorrectAnswer(), question.getDifficultyLevel(), quiz, question.getOptions(), question.getPoint());
        
        return questionRepository.save(obj3);
        
    }

    @Override
    public Question updateQuestion(Long questionId, UpdateQuestionRequest question) {
        Question existing = questionRepository.findById(questionId)
                .orElseThrow(() -> new QuestionNotFoundException("Question not found"));

        existing.setQuestionText(question.getQuestionText());
        existing.setCorrectAnswer(question.getCorrectAnswer());
        existing.setDifficultyLevel(question.getDifficultyLevel());
        existing.setOptions(question.getOptions());

        	Quiz quiz = quizRepository.findById(question.getQuizId()).orElseThrow(() -> new QuizNotFoundException("Quiz not found"));
        	existing.setQuizId(quiz);
        	existing.setPoint(question.getPoint());
        return questionRepository.save(existing);
    }
    
    

    @Override
    public void deleteQuestion(Long questionId) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new QuestionNotFoundException("Question not found"));
        questionRepository.delete(question);
    }

    @Override
    public List<Question> getQuestionsByQuiz(Long quizId) {
    	Quiz quiz = quizRepository.findById(quizId).orElseThrow(() -> new QuizNotFoundException("Quiz not found"));
        return questionRepository.findByQuizId(quiz);
    }

    @Override
    public List<Question> getQuestionsByQuizAndDifficulty(Long quizId, String difficulty) {
    	
    	Quiz quiz = quizRepository.findById(quizId).orElseThrow(() -> new QuizNotFoundException("Quiz not found"));

        return questionRepository.findByQuizIdAndDifficultyLevel(quiz, difficulty);
    }


}