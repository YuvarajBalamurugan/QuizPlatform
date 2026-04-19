package com.quiz.quizsystem.dto;

import java.util.List;

public class QuestionRequestDto {
	
	private String question;
	private String answer;
	private String difficultyLevel;
	private Long quizId;
	private List<String> option;
	private int point;
	
	public QuestionRequestDto() {
		
	}

	public QuestionRequestDto(String question, String answer,  String difficultyLevel, Long quizId,
			 List<String> option,int point) {
	
		this.question = question;
		this.answer = answer;
		this.difficultyLevel = difficultyLevel;
		this.quizId = quizId;
		
		this.option = option;
		this.point=point;
	}

	public String getQuestion() {
		return question;
	}

	public void setQuestion(String question) {
		this.question = question;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}


	public String getDifficultyLevel() {
		return difficultyLevel;
	}

	public void setDifficultyLevel(String difficultyLevel) {
		this.difficultyLevel = difficultyLevel;
	}

	public Long getQuizId() {
		return quizId;
	}

	public void setQuizId(Long quizId) {
		this.quizId = quizId;
	}

	

	public List<String> getOption() {
		return option;
	}

	public void setOption(List<String> option) {
		this.option = option;
	}

	public int getPoint() {
		return point;
	}

	public void setPoint(int point) {
		this.point = point;
	}
	
	
	
	
}
