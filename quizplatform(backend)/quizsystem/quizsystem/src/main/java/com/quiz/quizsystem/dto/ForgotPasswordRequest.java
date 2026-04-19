package com.quiz.quizsystem.dto;

public class ForgotPasswordRequest {

	private String username;
	private String secretAnswer;
	private String newPassword;
	
    public ForgotPasswordRequest() {
		
	}
	
	public ForgotPasswordRequest(String username, String secretAnswer, String newPassword) {
		this.username = username;
		this.secretAnswer = secretAnswer;
		this.newPassword = newPassword;
	}
	
	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getSecretAnswer() {
		return secretAnswer;
	}

	public void setSecretAnswer(String secretAnswer) {
		this.secretAnswer = secretAnswer;
	}

	public String getNewPassword() {
		return newPassword;
	}

	public void setNewPassword(String newPassword) {
		this.newPassword = newPassword;
	}
}