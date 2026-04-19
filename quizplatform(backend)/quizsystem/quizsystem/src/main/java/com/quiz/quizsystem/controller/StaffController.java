
package com.quiz.quizsystem.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quiz.quizsystem.dto.CreateStudentRequest;
import com.quiz.quizsystem.dto.QuizUpdateById;
import com.quiz.quizsystem.dto.ResultResponseDTO;
import com.quiz.quizsystem.dto.StudentDataResponse;
import com.quiz.quizsystem.dto.UpdatePasswordRequest;
import com.quiz.quizsystem.dto.UpdateQuestionRequest;
import com.quiz.quizsystem.model.User;
import com.quiz.quizsystem.service.QuestionService;
import com.quiz.quizsystem.service.QuizService;
import com.quiz.quizsystem.service.ResultService;
import com.quiz.quizsystem.service.StaffService;

@RestController

@RequestMapping("/api/staff")

@CrossOrigin(origins = "http://localhost:4200")

public class StaffController {

private final StaffService staffService;
private final ResultService resultService;
private final QuestionService questionService;
private final QuizService quizService;


public StaffController(StaffService staffService, ResultService resultService, QuestionService questionService, QuizService quizService) {

    this.staffService = staffService;
    this.resultService = resultService;
    this.questionService = questionService;
    this.quizService = quizService;

}

@PutMapping("/question/{id}")
public ResponseEntity<?> updateQuestion(@PathVariable Long id, @RequestBody UpdateQuestionRequest request) {
    return ResponseEntity.ok(questionService.updateQuestion(id, request));
}

@PutMapping("/quiz/{id}")
public ResponseEntity<?> updateQuiz(@PathVariable Long id, @RequestBody QuizUpdateById request) {
    return ResponseEntity.ok(quizService.updateQuiz(id, request));
}

@GetMapping("/results/students/{staffId}")
public ResponseEntity<List<ResultResponseDTO>> getResultsByStaffStudents(@PathVariable Long staffId) {
    return ResponseEntity.ok(resultService.getResultsByStaffStudents(staffId));
}


@PostMapping("/create-student")

public ResponseEntity<User> createStudent(@RequestBody CreateStudentRequest request) {

	User student = staffService.createStudent(request);

    if(student!=null) {

    	return ResponseEntity.ok(student);

    }

    else {

    	return ResponseEntity.status(404).body(student);

    }

}


@GetMapping("/viewStudentByStaffId/{id}")

public ResponseEntity<?> getStudentsByStaffId(@PathVariable Long id){
	List<StudentDataResponse> students = staffService.getStudentsByStaffId(id);
	if(students.isEmpty()){
		return ResponseEntity.status(204).body(students);
	}
	return ResponseEntity.ok(students);
}

@GetMapping("/viewall-student")

public ResponseEntity<List<StudentDataResponse>> getAllStudent() {

	List<StudentDataResponse> student = staffService.getAllStudent();

    if(student!=null) {

    	return ResponseEntity.ok(student);

    }

    else {

    	return ResponseEntity.status(404).body(student);

    }

}



@GetMapping("/view-student/{id}")

public ResponseEntity<StudentDataResponse> getStudentById(@PathVariable Long id) {
    	return ResponseEntity.ok(staffService.getStudentById(id));
}




@PutMapping("/activate/{id}")

public ResponseEntity<StudentDataResponse> activate(@PathVariable Long id) {
    	return ResponseEntity.ok(staffService.activateStudent(id));
}



@PutMapping("/deactivate/{id}")

public ResponseEntity<StudentDataResponse> deactivate(@PathVariable Long id) {

	return ResponseEntity.ok(staffService.deactivateStudent(id));
}



@PutMapping("/updatePassword")

public ResponseEntity<String> updatePasswordforAdmin(@RequestBody UpdatePasswordRequest request){

	String result = staffService.updatePasswordStaff(request);

	if(result.equalsIgnoreCase("New Password is updated")) {

		return ResponseEntity.ok(result);

	}

	return ResponseEntity.status(400).body(result);

}

}
