package com.quiz.quizsystem.service;

import java.util.List;

import com.quiz.quizsystem.dto.CreateStaffRequest;
import com.quiz.quizsystem.dto.StudentDataResponse;
import com.quiz.quizsystem.dto.UpdatePasswordRequest;
import com.quiz.quizsystem.model.User;

public interface AdminService {
	
	User createStaff(CreateStaffRequest request);
	
	List<User> getAllStaff();
	
	User getStaffById(Long id);
	
	List<StudentDataResponse> getStudentsByStaffId(Long id);
	
	User activateStaff(Long id);
	
	User deactivateStaff(Long id);
	
	String updatePassword(UpdatePasswordRequest request);

}
