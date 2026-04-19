package com.quiz.quizsystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quiz.quizsystem.dto.ResultResponseDTO;
import com.quiz.quizsystem.service.ResultService;

@RestController
@RequestMapping("/api/result")
public class ResultController {

    private final ResultService resultService;

    public ResultController(ResultService resultService) {
        this.resultService = resultService;
    }

    

    @GetMapping
    public List<ResultResponseDTO> getAllResults() {
        return resultService.getAllResults();
    }

    @GetMapping("/{id}")
    public ResultResponseDTO getResultById(@PathVariable Long id) {
        return resultService.getResultById(id);
    }

    @GetMapping("/user/{userId}")
    public List<ResultResponseDTO> getResultsByUser(
            @PathVariable Long userId) {
        return resultService.getResultsByUser(userId);
    }

    @GetMapping("/quiz/{quizId}")
    public List<ResultResponseDTO> getResultsByQuiz(
            @PathVariable Long quizId) {
        return resultService.getResultsByQuiz(quizId);
    }
}
