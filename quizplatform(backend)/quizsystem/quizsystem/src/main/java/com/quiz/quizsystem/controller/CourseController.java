package com.quiz.quizsystem.controller;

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

import com.quiz.quizsystem.dto.CourseCreationRequest;
import com.quiz.quizsystem.dto.CourseDataByCourseIdResponse;
import com.quiz.quizsystem.dto.CourseUpdateRequest;
import com.quiz.quizsystem.exception.CourseNotFoundException;
import com.quiz.quizsystem.exception.DuplicateCourseException;
import com.quiz.quizsystem.model.Course;
import com.quiz.quizsystem.service.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping("/create")
    public ResponseEntity <?> createCourse(@RequestBody CourseCreationRequest course) {
    	try {
    	
    		Course saved = courseService.createCourse(course);
            return new ResponseEntity<> (saved,HttpStatus.CREATED);
    		}
    	catch(DuplicateCourseException ex)
    	{ 
    		return ResponseEntity
    				.status(HttpStatus.CONFLICT)
    				.body(ex.getMessage());
    				
    	}
    	
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable Long id) {
        try {
            CourseDataByCourseIdResponse course = courseService.getCourseById(id);
            return ResponseEntity.ok(course);
        } catch (CourseNotFoundException ex) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage());
        }
    }

    
    @GetMapping("/viewall-course")
    public ResponseEntity<?> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }
    
    @GetMapping("/manager/{id}")
    public ResponseEntity<?> getCoursesByManager(@PathVariable Long id){
    	return ResponseEntity.ok(courseService.getCoursesByManagerId(id));
    }
    
    
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(
            @PathVariable Long id,
            @RequestBody CourseUpdateRequest course) {
        try {
            Course updated = courseService.updateCourse(id, course);
            return ResponseEntity.ok(updated);
        } catch (CourseNotFoundException ex) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage());
        }
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        try {
            courseService.deleteCourse(id);
            return ResponseEntity.noContent().build();
        } catch (CourseNotFoundException ex) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage());
        }
    }
}