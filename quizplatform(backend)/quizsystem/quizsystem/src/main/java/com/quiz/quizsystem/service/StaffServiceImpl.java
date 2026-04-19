
package com.quiz.quizsystem.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.quiz.quizsystem.dto.CreateStudentRequest;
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
public class StaffServiceImpl implements StaffService{
	
	
	private final StaffRepository staffRepository;
	
	private final UserRepository userRepository;
	
	public StaffServiceImpl(StaffRepository staffRepository,UserRepository userRepository) {
		this.staffRepository=staffRepository;
		this.userRepository=userRepository;
	}
	
	public User createStudent(CreateStudentRequest request) {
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

		

		user.setRole(Role.STUDENT);

		user.setActive(true);


		if(staffRepository.findByStudentname(request.getUsername())!=null) {

			return null;

		}

		Student student = new Student();
		
		if(!vp.validateUsername(request.getUsername())) {
			throw new RuntimeException("Username does not meet the condition");
		}
		
		if(!vp.validatePassword(request.getPassword())) {
			throw new RuntimeException("Password does not meet the condition");
		}

		student.setStudentname(request.getUsername());

		student.setPassword(request.getPassword());

		student.setSecretQuestion(request.getSecretQuestion());

		student.setSecretAnswer(request.getSecretAnswer());

		

		student.setRole(Role.STUDENT);

		student.setActive(true);
		
		User userdata = userRepository.findById(request.getStaffId()).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
		
		student.setStaffId(userdata);
		
		
		staffRepository.save(student);
		
		
	

		return userRepository.save(user);
		
	

	}
	
	

public List<StudentDataResponse> getAllStudent(){

	List<Student> obj = staffRepository.findAll();

	List<StudentDataResponse> students = new ArrayList<>();

	for(Student student:obj) {
		    User user = userRepository.findById(student.getStaffId().getId()).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
			students.add(new StudentDataResponse(student.getId(),student.getStudentname(),student.getPassword(),student.getSecretQuestion(),student.getSecretAnswer(),student.isActive(),user.getId()));
		}
	
	

	return students;

}




public StudentDataResponse getStudentById(Long id) {

    Student student = staffRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    
	StudentDataResponse response = new StudentDataResponse(student.getId(),student.getStudentname(),student.getPassword(),student.getSecretQuestion(),student.getSecretAnswer(),student.isActive(),student.getStaffId().getId());
	
	return response;
	

}



public StudentDataResponse activateStudent(Long id){

   Student student = staffRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
   
	User user = userRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

	user.setActive(true);
	
    student.setActive(true);
   
    staffRepository.save(student);
   
   StudentDataResponse response = new StudentDataResponse(student.getId() ,student.getStudentname(),student.getPassword(),student.getSecretQuestion(),student.getSecretAnswer(),student.isActive(),student.getStaffId().getId());
   
   userRepository.save(user);
   
   return response;

}



public StudentDataResponse deactivateStudent(Long id) {

	Student student = staffRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
	
	User user = userRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
	
    user.setActive(false);
	   
	student.setActive(false);
	   
	   staffRepository.save(student);
	   
	   StudentDataResponse response = new StudentDataResponse(student.getId(), student.getStudentname(),student.getPassword(),student.getSecretQuestion(),student.getSecretAnswer(),student.isActive(),student.getStaffId().getId());
	   
	   userRepository.save(user);
	  
	   return response;
	   

}



public String updatePasswordStaff(UpdatePasswordRequest request) {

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

public User viewPersonaldetail(String username) {
	User user = userRepository.findByUsername(username);
	return user;
	
}

@Override
public List<StudentDataResponse> getStudentsByStaffId(Long id) {
	// TODO Auto-generated method stub
	User user = userRepository.findById(id).orElseThrow(() -> new CourseNotFoundException("User not found with id: "+id));
	
	List<Student> student = staffRepository.findStudentsByStaffId(user);

	List<StudentDataResponse> studentDataResponses = new ArrayList<>();
	for(Student s:student) {
		StudentDataResponse sd = new StudentDataResponse(s.getId(), s.getStudentname(), s.getPassword(), s.getSecretQuestion(), s.getSecretAnswer(), s.isActive(), id);
		studentDataResponses.add(sd);
	}
    return studentDataResponses;
}

}

