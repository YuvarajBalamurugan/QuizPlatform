package com.quiz.quizsystem.dto;


public class CreateStudentRequest {



	private String username;

	private String password;

	private String secretQuestion;

	private String secretAnswer;

    private Long staffId;
    
    public CreateStudentRequest(String username, String password, String secretQuestion, String secretAnswer,
			Long staffId) {
		this.username = username;
		this.password = password;
		this.secretQuestion = secretQuestion;
		this.secretAnswer = secretAnswer;
		this.staffId = staffId;
	}



	public CreateStudentRequest() {
		
	}




	public String getUsername() {

	    return username;

	}



	public void setUsername(String username) {

	    this.username = username;

	}



	public String getPassword() {

	    return password;

	}



	public void setPassword(String password) {

	    this.password = password;

	}



	public String getSecretQuestion() {

	    return secretQuestion;

	}



	public void setSecretQuestion(String secretQuestion) {

	    this.secretQuestion = secretQuestion;

	}



	public String getSecretAnswer() {

	    return secretAnswer;

	}



	public void setSecretAnswer(String secretAnswer) {

	    this.secretAnswer = secretAnswer;

	}
	
	public Long getStaffId() {
		return staffId;
	}



	public void setStaffId(Long staffId) {
		this.staffId = staffId;
	}

}

