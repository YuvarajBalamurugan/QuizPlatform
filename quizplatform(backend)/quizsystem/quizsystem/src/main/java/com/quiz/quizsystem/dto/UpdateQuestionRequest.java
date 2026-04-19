package com.quiz.quizsystem.dto;
import java.util.*;
public class UpdateQuestionRequest {

	private String questionText;
	private String correctAnswer;
	private String difficultyLevel;
	private Long quizId;
	private ArrayList<String> options;
	private Integer point;
	public UpdateQuestionRequest() {}

	public UpdateQuestionRequest(String questionText, String correctAnswer, String difficultyLevel,
			Long quizId, ArrayList<String> options,Integer point) {
		
		this.questionText = questionText;
		this.correctAnswer = correctAnswer;
		this.difficultyLevel = difficultyLevel;
		this.quizId = quizId;
		this.options = options;
		this.point=point;
	}
	public String getQuestionText() {
		return questionText;
	}
	public void setQuestionText(String questionText) {
		this.questionText = questionText;
	}
	public String getCorrectAnswer() {
		return correctAnswer;
	}
	public void setCorrectAnswer(String correctAnswer) {
		this.correctAnswer = correctAnswer;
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
	public ArrayList<String> getOptions() {
		return options;
	}
	public void setOptions(ArrayList<String> options) {
		this.options = options;
	}
	public Integer getPoint() {
		return point;
	}
	public void setPoint(Integer point) {
		this.point = point;
	}
	
	
	
}