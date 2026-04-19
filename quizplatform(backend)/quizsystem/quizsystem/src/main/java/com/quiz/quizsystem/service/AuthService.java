package com.quiz.quizsystem.service;

import com.quiz.quizsystem.dto.ForgotPasswordRequest;
import com.quiz.quizsystem.dto.LoginRequest;
import com.quiz.quizsystem.dto.LoginResponse;

import jakarta.servlet.http.HttpSession;


public interface AuthService {
	
	LoginResponse login(LoginRequest request,HttpSession session);
	
	String getSecretQuestion(String username);
	
	String resetPassword(ForgotPasswordRequest request);
	
    String logout(HttpSession session);
	
	
}
