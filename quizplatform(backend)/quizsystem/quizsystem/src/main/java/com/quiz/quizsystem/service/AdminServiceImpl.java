package com.quiz.quizsystem.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.quiz.quizsystem.dto.CreateStaffRequest;
import com.quiz.quizsystem.dto.StudentDataResponse;

import com.quiz.quizsystem.dto.UpdatePasswordRequest;
import com.quiz.quizsystem.enums.Role;
import com.quiz.quizsystem.exception.CourseNotFoundException;
import com.quiz.quizsystem.helper.Helper;
import com.quiz.quizsystem.model.Student;
import com.quiz.quizsystem.model.User;
import com.quiz.quizsystem.repository.StaffRepository;
import com.quiz.quizsystem.repository.UserRepository;

@Service
public class AdminServiceImpl implements AdminService{

private final UserRepository userRepository;
private final StaffRepository staffRepository;



public AdminServiceImpl(UserRepository userRepository,StaffRepository staffRepository) {

	this.userRepository=userRepository;
	this.staffRepository=staffRepository;

}




public User createStaff(CreateStaffRequest request) {
	
	Helper vp = new Helper();

	if(userRepository.findByUsername(request.getUsername())!=null) {

		return null;

	}

	User user = new User();
	
	if(!vp.validateUsername(request.getUsername())) {
		throw new RuntimeException("Username does not meet the condition");
	}
	
	if(!vp.validatePassword(request.getPassword())) {
		throw new RuntimeException("Password does not meet the condition");
	}

	user.setUsername(request.getUsername());

	user.setPassword(request.getPassword());

	user.setSecretQuestion(request.getSecretQuestion());

	user.setSecretAnswer(request.getSecretAnswer());

	

	user.setRole(Role.STAFF);

	user.setActive(true);

	

	return userRepository.save(user);

}


public List<User> getAllStaff(){

	List<User> obj = userRepository.findAll();

	List<User> staff = new ArrayList<>();

	for(User u:obj) {

		if(u.getRole()==Role.STAFF) {

			staff.add(u);

		}

	}
	

	return staff;

}



public User getStaffById(Long id) {

    return userRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
}


public List<StudentDataResponse> getStudentsByStaffId(Long id) {
	
	User user = userRepository.findById(id).orElseThrow(() -> new CourseNotFoundException("User not found with id: "+id));
	
	List<Student> student = staffRepository.findStudentsByStaffId(user);

	List<StudentDataResponse> studentDataResponses = new ArrayList<>();
	for(Student s:student) {
		StudentDataResponse sd = new StudentDataResponse(s.getId(), s.getStudentname(), s.getPassword(), s.getSecretQuestion(), s.getSecretAnswer(), s.isActive(), id);
		studentDataResponses.add(sd);
	}
	

    return studentDataResponses;

}


public User activateStaff(Long id){

   User user = userRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
   
   user.setActive(true);
   
   return userRepository.save(user);
   

}



public User deactivateStaff(Long id) {

	User user = userRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
	   
	   user.setActive(false);
	   
	   return userRepository.save(user);
	   

}



public String updatePassword(UpdatePasswordRequest request) {

	User staff = userRepository.findByUsername(request.getUsername());
	
	Helper vp = new Helper();
	
	if(staff==null) {

		return "Staff not found";

	}

	

	if(!staff.getPassword().equals(request.getCurrentPassword())) {

		return "Current Password is incorrect";

	}

	else {
        
		if(vp.validatePassword(request.getNewPassword())) {
		staff.setPassword(request.getNewPassword());
		
		userRepository.save(staff);

		return "New Password is updated";
		
		}
		else {
			return "Password does not meet the condition";
		}
	

	}

}

}

