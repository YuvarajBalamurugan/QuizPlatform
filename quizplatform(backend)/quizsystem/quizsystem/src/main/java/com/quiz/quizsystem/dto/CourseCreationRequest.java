package com.quiz.quizsystem.dto;


public class CourseCreationRequest {

	private String courseName;
	private Long staffId;
	
	public CourseCreationRequest(String courseName, Long staffId) {
		
		this.courseName = courseName;
		this.staffId = staffId;
	}
	public CourseCreationRequest() {
		
	}
	

	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public Long getStaffId() {
		return staffId;
	}
	public void setStaffId(Long staffId) {
		this.staffId = staffId;
	}
}
