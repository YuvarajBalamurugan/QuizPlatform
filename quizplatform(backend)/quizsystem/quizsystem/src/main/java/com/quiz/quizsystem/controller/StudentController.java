package com.quiz.quizsystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quiz.quizsystem.dto.UpdatePasswordRequest;
import com.quiz.quizsystem.service.CourseService;
import com.quiz.quizsystem.service.StudentService;

@RestController

@RequestMapping("/api/student")

@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class StudentController {
	
	private final StudentService studentService;

	private final CourseService courseService;
	
	public StudentController(StudentService studentService,CourseService courseService) {
		this.studentService=studentService;
		this.courseService=courseService;
	}
	
	@PostMapping("/enroll/{studentid}/{courseid}")
	public ResponseEntity<?> enrollCourse(@PathVariable Long studentid,@PathVariable Long courseid){
		return ResponseEntity.ok(studentService.enrollCourse(studentid, courseid));
	}
	
	@GetMapping("/readAllEnrollCourse/{studentid}")
	public ResponseEntity<?> getEnrolledCourses(@PathVariable Long studentid){
		return ResponseEntity.ok(studentService.getAllCourseEnroll(studentid));
	}
	
	@GetMapping("/readCourse/{courseid}")
	public ResponseEntity<?> getCourse(@PathVariable Long courseid){
		return ResponseEntity.ok(studentService.getCourseByid(courseid));
	}

	@GetMapping("/viewall-course")
	public ResponseEntity<?> getAllCourses() {
		return ResponseEntity.ok(courseService.getAllCourses());
	}
	
	
	@PutMapping("/updatePassword")

	public ResponseEntity<String> updatePasswordforAdmin(@RequestBody UpdatePasswordRequest request){

		String result = studentService.updatePasswordStudent(request);

		if(result.equalsIgnoreCase("New Password is updated")) {

			return ResponseEntity.ok(result);

		}

		return ResponseEntity.status(400).body(result);

	}

}