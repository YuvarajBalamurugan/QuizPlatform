package com.quiz.quizsystem.dto;

public class CourseDataByCourseIdResponse {

	private Long staffId;
	private String courseName;
	
	public CourseDataByCourseIdResponse(Long staffId, String courseName) {
		
		this.staffId = staffId;
		this.courseName = courseName;
	}

	public CourseDataByCourseIdResponse() {
		
	}
	

	public Long getStaffId() {
		return staffId;
	}

	public void setStaffId(Long staffId) {
		this.staffId = staffId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	

}
