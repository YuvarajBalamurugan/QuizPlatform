
package com.quiz.quizsystem.dto;

public class CourseUpdateRequest {

	private String coursename;
	
    public CourseUpdateRequest() {
		
	}

	public CourseUpdateRequest(String coursename) {

		this.coursename = coursename;
	}
	
	public String getCoursename() {
		return coursename;
	}

	public void setCoursename(String coursename) {
		this.coursename = coursename;
	}


}
