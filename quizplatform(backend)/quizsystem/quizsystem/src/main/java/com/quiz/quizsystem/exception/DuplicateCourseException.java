package com.quiz.quizsystem.exception;

public class DuplicateCourseException extends RuntimeException{
	public DuplicateCourseException(String message)
	{
		super(message);
	}
}