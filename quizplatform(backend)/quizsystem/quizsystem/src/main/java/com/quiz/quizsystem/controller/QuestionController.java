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

import com.quiz.quizsystem.dto.CreateQuestionRequest;
import com.quiz.quizsystem.dto.UpdateQuestionRequest;
import com.quiz.quizsystem.model.Question;
import com.quiz.quizsystem.service.QuestionService;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    public ResponseEntity<?> addQuestion(@RequestBody CreateQuestionRequest question) {
        Question response = questionService.addQuestion(question);
        return ResponseEntity.ok(response);
    }
    

    
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateQuestion(
            @PathVariable Long id,
            @RequestBody UpdateQuestionRequest question) {

        Question updatedQuestion = questionService.updateQuestion(id, question);

        if (updatedQuestion != null) {
            return ResponseEntity.ok(updatedQuestion); // 200 OK
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Quiz with id " + id + " not found");
        }
    }

   

    @DeleteMapping("/{id}")
    public String deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return "Question deleted successfully";
    }

    @GetMapping("/quiz/{quizId}")
    public List<Question> getByQuiz(@PathVariable Long quizId) {
        return questionService.getQuestionsByQuiz(quizId);
    }

    @GetMapping("/quiz/{quizId}/difficulty/{difficulty}")
    public List<Question> getByQuizAndDifficulty(@PathVariable Long quizId,
                                                 @PathVariable String difficulty) {
        return questionService.getQuestionsByQuizAndDifficulty(quizId, difficulty);
    }

    
}