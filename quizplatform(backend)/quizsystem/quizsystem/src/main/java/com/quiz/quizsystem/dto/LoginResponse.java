package com.quiz.quizsystem.dto;

import com.quiz.quizsystem.enums.Role;

import jakarta.servlet.http.HttpSession;

public class LoginResponse {
	
	private String message;
	private Long userid;
	private String username;
	private HttpSession session;
	
	private Role role;
	
	public LoginResponse() {
		
	}
	
	public LoginResponse(String message,Long userid, String username, Role role,HttpSession session) {
		this.message = message;
		this.userid =userid;
		this.username=username;
		this.role = role;
		this.session = session;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	

	public Long getUserid() {
		return userid;
	}

	public void setUserid(Long userid) {
		this.userid = userid;
	}
	
	
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}


	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public HttpSession getSession() {
		return session;
	}

	public void setSession(HttpSession session) {
		this.session = session;
	}
	
	
	
}
