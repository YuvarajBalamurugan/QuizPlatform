package com.quiz.quizsystem.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.quiz.quizsystem.dto.ResultResponseDTO;
import com.quiz.quizsystem.model.Quiz;
import com.quiz.quizsystem.model.Result;
import com.quiz.quizsystem.model.User;
import com.quiz.quizsystem.repository.QuizRepository;
import com.quiz.quizsystem.repository.ResultRepository;
import com.quiz.quizsystem.repository.UserRepository;

@Service
public class ResultServiceImpl implements ResultService {
	
	

    private final ResultRepository resultRepository;

    private final UserRepository userRepository;
    
    private final QuizRepository quizRepository;

    public ResultServiceImpl(ResultRepository resultRepository, UserRepository userRepository, QuizRepository quizRepository) {
        this.resultRepository = resultRepository;
        this.userRepository = userRepository;
        this.quizRepository = quizRepository;
    }

    @Override
    public List<ResultResponseDTO> getResultsByStaffStudents(Long staffId) {
        User staff = userRepository.findById(staffId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Staff not found"));
        return resultRepository.findByQuizId_CourseId_ManagerId(staff).stream()
            .map(this::mapToDTO)
            .collect(Collectors.toList());
    }


    @Override
    public List<ResultResponseDTO> getAllResults() {
        return resultRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ResultResponseDTO getResultById(Long id) {
        return mapToDTO(
                resultRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Result not found")));
    }

    @Override
    public List<ResultResponseDTO> getResultsByUser(Long userId) {
    	
    	User user = userRepository.findById(userId).orElseThrow(() ->
        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return resultRepository.findByUserId(user)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ResultResponseDTO> getResultsByQuiz(Long quizId) {
    	
    	Quiz quiz = quizRepository.findById(quizId).orElseThrow(() ->
        new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));
    	
        return resultRepository.findByQuizId(quiz)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ResultResponseDTO mapToDTO(Result result) {

        ResultResponseDTO dto = new ResultResponseDTO();

        dto.setId(result.getId());
        dto.setUserName(result.getUserName());


        dto.setUserId(result.getUserId().getId());
        dto.setQuizId(result.getQuizId().getQuizId());
        dto.setQuizName(result.getQuizId().getTitle());

        dto.setOverallQuestions(result.getOverallQuestions());
        dto.setAttendedQuestions(result.getAttendedQuestions());
        dto.setCorrectCount(result.getCorrectCount());
        dto.setWrongCount(result.getWrongCount());
        dto.setScore(result.getScore());

        return dto;
    }

}