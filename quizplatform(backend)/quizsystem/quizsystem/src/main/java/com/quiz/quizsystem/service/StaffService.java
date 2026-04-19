package com.quiz.quizsystem.service;

import java.util.List;

import com.quiz.quizsystem.dto.CreateStudentRequest;
import com.quiz.quizsystem.dto.StudentDataResponse;
import com.quiz.quizsystem.dto.UpdatePasswordRequest;
import com.quiz.quizsystem.model.User;

public interface StaffService {
	
    User createStudent(CreateStudentRequest request);
	
	List<StudentDataResponse> getAllStudent();
	
	StudentDataResponse getStudentById(Long id);
	
	StudentDataResponse activateStudent(Long id);
	
	StudentDataResponse deactivateStudent(Long id);
	
	String updatePasswordStaff(UpdatePasswordRequest request);
	
	User viewPersonaldetail(String username);

    List<StudentDataResponse> getStudentsByStaffId(Long id);

}