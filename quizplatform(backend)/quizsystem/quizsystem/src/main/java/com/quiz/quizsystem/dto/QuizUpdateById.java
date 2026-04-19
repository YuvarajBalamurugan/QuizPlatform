package com.quiz.quizsystem.dto;

public class QuizUpdateById {
	private String title;
	private int duration;
	private int totalMarks;
	private Long courseId;
	
	public QuizUpdateById() {}

	public QuizUpdateById(String title, int duration, int totalMarks, Long courseId) {
	
		this.title = title;
		this.duration = duration;
		this.totalMarks = totalMarks;
		this.courseId = courseId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public int getTotalMarks() {
		return totalMarks;
	}
	public void setTotalMarks(int totalMarks) {
		this.totalMarks = totalMarks;
	}
	public Long getCourseId() {
		return courseId;
	}
	public void setCourseId(Long courseId) {
		this.courseId = courseId;
	}
	

}