package com.quiz.quizsystem.dto;

public class CourseDataByStaffResponse {
	
	private Long courseId;
	
	private String coursename;
	
	
	public CourseDataByStaffResponse(Long courseId, String coursename) {
		
		this.courseId = courseId;
		this.coursename = coursename;
	}

	public CourseDataByStaffResponse() {
		
	}
	
	public Long getCourseId() {
		return courseId;
	}

	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}

	public String getCoursename() {
		return coursename;
	}

	public void setCoursename(String coursename) {
		this.coursename = coursename;
	}
}

