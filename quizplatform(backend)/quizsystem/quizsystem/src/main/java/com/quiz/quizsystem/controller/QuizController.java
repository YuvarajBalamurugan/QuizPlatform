package com.quiz.quizsystem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quiz.quizsystem.dto.CreateQuizRequest;
import com.quiz.quizsystem.dto.*;

import com.quiz.quizsystem.model.Quiz;
import com.quiz.quizsystem.service.QuizService;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping
    public ResponseEntity<?> createQuiz(@RequestBody CreateQuizRequest quiz) {
        Quiz response = quizService.createQuiz(quiz);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateQuiz(
            @PathVariable Long id,
            @RequestBody QuizUpdateById quiz) {

        Quiz updatedQuiz = quizService.updateQuiz(id, quiz);

        if (updatedQuiz != null) {
            return ResponseEntity.ok(updatedQuiz); // 200 OK
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Quiz with id " + id + " not found");
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteQuiz(@PathVariable Long id) {

        boolean deleted = quizService.deleteQuiz(id);

        if (deleted) {
            return ResponseEntity.ok("Quiz deleted successfully");
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Quiz with id " + id + " not found");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getQuizById(@PathVariable Long id) {
    	Quiz quiz = quizService.getQuizById(id);
    	
        if (quiz != null) {
            return ResponseEntity.ok(quiz);   // 200 OK
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Quiz with id " + id + " not found");
        }
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<?> getQuizzesByCourse(@PathVariable Long courseId) {

        List<Quiz> quizzes = quizService.getQuizzesByCourse(courseId);

        if (quizzes != null) {
            return ResponseEntity.ok(quizzes);
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No quizzes found for course id " + courseId);
        }
    }
    @PutMapping("/{id}/publish")
    public ResponseEntity<?> publishQuiz(@PathVariable Long id) {

        Quiz quiz = quizService.publishQuiz(id);

        if (quiz != null) {
            return ResponseEntity.ok(quiz);   // 200 OK
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Quiz with id " + id + " not found");
        }
    }
}
