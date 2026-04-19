package com.quiz.quizsystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quiz.quizsystem.dto.AnswerDto;
import com.quiz.quizsystem.dto.QuestionShowResponse;
import com.quiz.quizsystem.model.Result;
import com.quiz.quizsystem.service.AdaptiveQuizService;

@RestController
@RequestMapping("/api/adaptive")
public class AdaptiveQuizController {

    private final AdaptiveQuizService service;

    public AdaptiveQuizController(AdaptiveQuizService service) {
        this.service = service;
    }

    //  Start quiz attempt
    @PostMapping("/start/{quizId}/{userId}")
    public ResponseEntity<?> start(@PathVariable Long quizId,@PathVariable Long userId) {
        return ResponseEntity.ok(service.startAttempt(quizId,userId));
    }

    // Get next question
    @PostMapping("/next/{userId}")
    public ResponseEntity<QuestionShowResponse> next(
            @PathVariable Long userId,
            @RequestBody AnswerDto answerDto) {

        return ResponseEntity.ok(service.getNextQuestion(answerDto, userId));
    }

    // Submit answer
    @PostMapping("/submit/{userId}")
    public ResponseEntity<Result> submit(
            @PathVariable Long userId,
            @RequestBody AnswerDto dto) {

        return ResponseEntity.ok(service.submitAnswer(dto, userId));
    }
}

