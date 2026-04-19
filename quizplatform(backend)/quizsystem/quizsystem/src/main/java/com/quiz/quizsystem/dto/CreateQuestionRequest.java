package com.quiz.quizsystem.dto;
import java.util.*;

public class CreateQuestionRequest {
	private String questionText;
	private String correctAnswer;
	private String difficultyLevel;
	private Long quizId;
	private ArrayList<String> options;
	private int point;
	public CreateQuestionRequest(String questionText, String correctAnswer,  String difficultyLevel,
			Long quizId, ArrayList<String> options,int point) {
		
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
	public int getPoint() {
		return point;
	}
	public void setPoint(int point) {
		this.point = point;
	}
	
	
	
}