package com.quiz.quizsystem.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="course_enroll")
public class CourseEnroll {

	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="enroll_id")
    private Long enrollid;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="student_id")
    private Student studentid;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="course_id")
    private  Course courseid;
	
	private boolean isactive;

	public CourseEnroll() {
		
	}

	public CourseEnroll(Long enrollid, Student studentid, Course courseid, boolean isactive) {
		
		this.enrollid = enrollid;
		this.studentid = studentid;
		this.courseid = courseid;
		this.isactive = isactive;
	}

	public Long getEnrollid() {
		return enrollid;
	}

	public void setEnrollid(Long enrollid) {
		this.enrollid = enrollid;
	}

	public Student getStudentid() {
		return studentid;
	}

	public void setStudentid(Student studentid) {
		this.studentid = studentid;
	}

	public Course getCourseid() {
		return courseid;
	}

	public void setCourseid(Course courseid) {
		this.courseid = courseid;
	}

	public boolean isIsactive() {
		return isactive;
	}

	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
	}
	
}