package com.quiz.quizsystem.helper;

public class Helper {
	
	public boolean validatePassword(String password) {
		String pattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9\\s]).{8,128}$";
		boolean ok = password.matches(pattern);
		return ok;
	}
	
	public boolean validateUsername(String username) {
		String pattern = "^(?=(?:.*[A-Za-z]){4,})[A-Za-z][A-Za-z0-9]*\\d{2,}$";
		boolean ok = username.matches(pattern);
		return ok;
	}

}