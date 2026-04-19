
package com.quiz.quizsystem.dto;

public class SecretQuestionResponse {
	
	private String secretQuestion;
	
	public SecretQuestionResponse(String secretQuestion) {

		this.secretQuestion = secretQuestion;
	}

	public SecretQuestionResponse() {
		
	}
	
	public String getSecretQuestion() {
		return secretQuestion;
	}

	public void setSecretQuestion(String secretQuestion) {
		this.secretQuestion = secretQuestion;
	}


}

