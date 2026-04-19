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

import com.quiz.quizsystem.dto.CreateStaffRequest;
import com.quiz.quizsystem.dto.StudentDataResponse;
import com.quiz.quizsystem.dto.UpdatePasswordRequest;
import com.quiz.quizsystem.model.User;
import com.quiz.quizsystem.service.AdminService;

@RestController

@RequestMapping("/api/admin")

@CrossOrigin(origins = "http://localhost:4200")

public class AdminController {

private final AdminService adminService;



public AdminController(AdminService adminService) {

    this.adminService = adminService;

}


@PostMapping("/create-staff")

public ResponseEntity<User> createStaff(@RequestBody CreateStaffRequest staff) {

	User user = adminService.createStaff(staff);

    if(user!=null) {

    	return ResponseEntity.ok(user);

    }

    else {

    	return ResponseEntity.status(404).body(user);

    }

}



@GetMapping("/viewall-staff")

public ResponseEntity<List<User>> getAllStaff() {

	List<User> user = adminService.getAllStaff();

    if(user!=null) {

    	return ResponseEntity.ok(user);

    }

    else {

    	return ResponseEntity.status(404).body(user);

    }

}



@GetMapping("/view-staff/{id}")

public ResponseEntity<User> getStaffByUsername(@PathVariable Long id) {
    	return ResponseEntity.ok(adminService.getStaffById(id));
}


@GetMapping("/view-student/{id}")

public ResponseEntity<?> getStudentsByStaffId(@PathVariable Long id){
	List<StudentDataResponse> students = adminService.getStudentsByStaffId(id);
	if(students.isEmpty()){
		return ResponseEntity.status(204).body(students);
	}
	return ResponseEntity.ok(students);
}






@PutMapping("/activate/{id}")

public ResponseEntity<User> activate(@PathVariable Long id) {
    	return ResponseEntity.ok(adminService.activateStaff(id));
}



@PutMapping("/deactivate/{id}")

public ResponseEntity<User> deactivate(@PathVariable Long id) {

	return ResponseEntity.ok(adminService.deactivateStaff(id));
}



@PutMapping("/updatePassword")

public ResponseEntity<String> updatePasswordforAdmin(@RequestBody UpdatePasswordRequest request){

	String result = adminService.updatePassword(request);

	if(result.equalsIgnoreCase("New Password is updated")) {

		return ResponseEntity.ok(result);

	}

	return ResponseEntity.status(400).body(result);

}

}
