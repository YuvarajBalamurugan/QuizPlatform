package com.quiz.quizsystem.exception;

public class QuizNotFoundException extends RuntimeException{

	public QuizNotFoundException(String msg) {
		super(msg);
	}
}
