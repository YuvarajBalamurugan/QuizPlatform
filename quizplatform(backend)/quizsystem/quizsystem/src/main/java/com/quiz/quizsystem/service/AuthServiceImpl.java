package com.quiz.quizsystem.service;

import org.springframework.stereotype.Service;

import com.quiz.quizsystem.dto.ForgotPasswordRequest;
import com.quiz.quizsystem.dto.LoginRequest;
import com.quiz.quizsystem.dto.LoginResponse;
import com.quiz.quizsystem.helper.Helper;
import com.quiz.quizsystem.model.User;
import com.quiz.quizsystem.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Service
public class AuthServiceImpl implements AuthService{

    private final UserRepository userRepository;

    public AuthServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //  LOGIN
    @Override
    public LoginResponse login(LoginRequest request, HttpSession session) {

        User user = userRepository.findByUsername(request.getUsername());

        if (user == null) {
            return new LoginResponse("User not found",0L, null,null,null);
        }

        if (!user.getPassword().equals(request.getPassword())) {
        	return new LoginResponse("Invalid password",0L,null,null,null);
        }

        if (!user.isActive()) {
        	return new LoginResponse("User account is inactive",0L,null,null,null);
        }
        
        session.setAttribute("LOGGED_IN_USER", user);
        return new LoginResponse("Login successful",user.getId(), user.getUsername(),user.getRole(),session);
    }

    //  GET SECRET QUESTION
    @Override
    public String getSecretQuestion(String username) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            return null;
        }

        return user.getSecretQuestion();
    }

    //  RESET PASSWORD
    @Override
    public String resetPassword(ForgotPasswordRequest request) {

        User user = userRepository.findByUsername(request.getUsername());
        
        Helper vp = new Helper();

        if (user == null) {
            return "User not found";
        }

        if (!user.getSecretAnswer().equalsIgnoreCase(request.getSecretAnswer())) {
            return "Incorrect secret answer";
        }
        
        if(!vp.validatePassword(request.getNewPassword())) {
        	return "Password does not meet the condition";
        }
        
        user.setPassword(request.getNewPassword());
        userRepository.save(user);

        return "Password updated successfully";
        
        
    }
    
    @Override
    public String logout(HttpSession session) {
    	session.invalidate();
    	return "LOGGED_OUT_SUCCESSFULLY";
    }
}

