package com.quiz.quizsystem.dto;

public class StudentDataResponse {
	
	private Long studentid;
	
	private String studentname;

	private String password;

	private String secretQuestion;

	private String secretAnswer;
	
	private boolean active;
	
	private Long staffId;

	public StudentDataResponse(Long studentid,String studentname, String password, String secretQuestion, String secretAnswer,boolean active,
			Long staffId) {

		this.studentid=studentid;
		this.studentname = studentname;
		this.password = password;
		this.secretQuestion = secretQuestion;
		this.secretAnswer = secretAnswer;
		this.active=active;
		this.staffId = staffId;
	}

	public StudentDataResponse() {
	
	}
	
	

	public Long getStudentid() {
		return studentid;
	}

	public void setStudentid(Long studentid) {
		this.studentid = studentid;
	}

	public String getStudentname() {
		return studentname;
	}

	public void setStudentname(String studentname) {
		this.studentname = studentname;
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

	
	
	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public Long getStaffId() {
		return staffId;
	}

	public void setStaffId(Long staffId) {
		this.staffId = staffId;
	}
	
	

}
