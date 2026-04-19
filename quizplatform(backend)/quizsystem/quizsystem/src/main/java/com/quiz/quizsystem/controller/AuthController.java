package com.quiz.quizsystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quiz.quizsystem.dto.ForgotPasswordRequest;
import com.quiz.quizsystem.dto.LoginRequest;
import com.quiz.quizsystem.dto.LoginResponse;
import com.quiz.quizsystem.service.AuthServiceImpl;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthServiceImpl authService;

    public AuthController(AuthServiceImpl authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request,HttpSession session) {
        LoginResponse response = authService.login(request,session);
    	if(response.getRole()!=null) {
    		return ResponseEntity.ok(response);
    	}
    	else {
    		return ResponseEntity.status(401).body(response);
    	}
    }

    @GetMapping("/secret-question/{username}")
    public ResponseEntity<?> getSecretQuestion(@PathVariable String username) {
    	
    	String question = authService.getSecretQuestion(username);
    	
    	if(question==null) {
    		return ResponseEntity.status(404).body("User not found");
    	}
    	
    	return ResponseEntity.ok(question);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody ForgotPasswordRequest request) {
    	
    	String result = authService.resetPassword(request);
    	if(result.equals("Password updated successfully")) {
          return ResponseEntity.ok(result);
        }
    	
    	return  ResponseEntity.status(400).body(result);
    
    }
    
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session){
    	String response = authService.logout(session);
    	return ResponseEntity.ok(response);
    }
}