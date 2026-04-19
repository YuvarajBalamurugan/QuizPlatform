
package com.quiz.quizsystem.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.quiz.quizsystem.dto.CourseCreationRequest;
import com.quiz.quizsystem.dto.CourseDataByCourseIdResponse;
import com.quiz.quizsystem.dto.CourseDataByStaffResponse;
import com.quiz.quizsystem.dto.CourseUpdateRequest;
import com.quiz.quizsystem.exception.CourseNotFoundException;
import com.quiz.quizsystem.exception.DuplicateCourseException;
import com.quiz.quizsystem.model.Course;
import com.quiz.quizsystem.model.User;
import com.quiz.quizsystem.repository.CourseRepository;
import com.quiz.quizsystem.repository.UserRepository;


@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    
    private final UserRepository userRepository;
    

    public CourseServiceImpl(CourseRepository courseRepository,UserRepository userRepository) {
        this.courseRepository = courseRepository;
        this.userRepository=userRepository;
    }

    @Override
    public Course createCourse(CourseCreationRequest course) {
    	User user = userRepository.findById(course.getStaffId()).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    	if(courseRepository.existsByCourseNameAndManagerId(course.getCourseName(),user))
    	{
    		throw new DuplicateCourseException(
    				"Course already exists for this manager");
    	}
    	Course obj = new Course();
    	obj.setCourseName(course.getCourseName());
    	obj.setManagerId(user);
    	return courseRepository.save(obj);
    	}

    @Override
    public CourseDataByCourseIdResponse getCourseById(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> 
                	new CourseNotFoundException("Course not found with id: "+courseId)
                	);
        
        User managerId = course.getManagerId();
        
        
        String coursename = course.getCourseName();
        
        CourseDataByCourseIdResponse res = new CourseDataByCourseIdResponse(managerId.getId(),coursename);
        
        return res;
    }
    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    
    @Override
    public Course updateCourse(Long id,CourseUpdateRequest request) {
        Course existing = courseRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        existing.setCourseName(request.getCoursename());
        return courseRepository.save(existing);
    }

    @Override
    public void deleteCourse(Long courseId) {
        courseRepository.deleteById(courseId);
    }
    
    
    @Override
    public List<CourseDataByStaffResponse> getCoursesByManagerId(Long managerId){
    	User user = userRepository.findById(managerId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    	List<Course> course = courseRepository.findByManagerId(user);
    	List<CourseDataByStaffResponse> response = new ArrayList<>();
    	
    	for(Course c : course) {
    		response.add(new CourseDataByStaffResponse(c.getCourseId(),c.getCourseName()));
    	}
    	
    	return response;
    	
    }
}

