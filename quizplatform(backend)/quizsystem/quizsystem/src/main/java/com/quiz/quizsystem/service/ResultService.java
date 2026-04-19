package com.quiz.quizsystem.service;

import java.util.List;

import com.quiz.quizsystem.dto.ResultResponseDTO;
import com.quiz.quizsystem.model.Result;

public interface ResultService {
	
	List<ResultResponseDTO> getAllResults();
	
	ResultResponseDTO getResultById(Long id);
	
	List<ResultResponseDTO> getResultsByUser(Long userId);
	
	List<ResultResponseDTO> getResultsByQuiz(Long quizId);
	
	List<ResultResponseDTO> getResultsByStaffStudents(Long staffId);
	
	ResultResponseDTO mapToDTO(Result result);

}
