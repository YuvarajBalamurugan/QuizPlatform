package com.quiz.quizsystem.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.quiz.quizsystem.dto.CreateQuizRequest;
import com.quiz.quizsystem.dto.QuizUpdateById;
import com.quiz.quizsystem.exception.CourseNotFoundException;
import com.quiz.quizsystem.model.Course;
import com.quiz.quizsystem.model.Quiz;
import com.quiz.quizsystem.repository.CourseRepository;
import com.quiz.quizsystem.repository.QuizRepository;

@Service
public class QuizServiceImpl implements QuizService {

    private final QuizRepository quizRepository;
    
    private final CourseRepository courseRepository;

    public QuizServiceImpl(QuizRepository quizRepository,CourseRepository courseRepository) {
        this.quizRepository = quizRepository;
        this.courseRepository=courseRepository;
    }

    @Override
    public Quiz createQuiz(CreateQuizRequest quiz) {
        Quiz obj = new Quiz();
        Course course = courseRepository.findById(quiz.getCourseId()).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));
        obj.setTitle(quiz.getTitle());
        obj.setTotalMarks(quiz.getTotalMarks());
        obj.setDuration(quiz.getDuration());
        obj.setCourseId(course);         
        return quizRepository.save(obj);
    }

    @Override
    public Quiz updateQuiz(Long quizId, QuizUpdateById quiz) {
    	
        Quiz existingQuiz = quizRepository.findById(quizId)
                .orElse(null);
        if (existingQuiz == null) {
            return null;
        }
        existingQuiz.setQuizId(quizId);
        existingQuiz.setTitle(quiz.getTitle());
        existingQuiz.setTotalMarks(quiz.getTotalMarks());
        existingQuiz.setDuration(quiz.getDuration());
        
        Course course = courseRepository.findById(quiz.getCourseId()).orElseThrow(() -> new CourseNotFoundException("Course not found"));
        existingQuiz.setCourseId(course);
        return quizRepository.save(existingQuiz);
    }

    

    @Override
    public boolean deleteQuiz(Long quizId) {
        if (quizRepository.existsById(quizId)) {
            quizRepository.deleteById(quizId);
            return true;
        }
        return false;
    }

    @Override
    public Quiz getQuizById(Long quizId) {
    	return quizRepository.findById(quizId).orElse(null);
    }

    @Override
    public List<Quiz> getQuizzesByCourse(Long courseId) {
    	
    	Course course = courseRepository.findById(courseId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));
        List<Quiz> quizzes = quizRepository.findByCourseId(course);

        if (quizzes == null || quizzes.isEmpty()) {
            return null;
        }

        return quizzes;
    }

    @Override
    public int calculateTotalMarks(Long quizId) {
        return getQuizById(quizId).getTotalMarks();
    }

    @Override
    public Quiz publishQuiz(Long quizId) {

        Quiz quiz = quizRepository.findById(quizId).orElse(null);

        if (quiz == null) {
            return null;
        }

        quiz.setPublished(true);   // assuming this field exists
        return quizRepository.save(quiz);
    }
}