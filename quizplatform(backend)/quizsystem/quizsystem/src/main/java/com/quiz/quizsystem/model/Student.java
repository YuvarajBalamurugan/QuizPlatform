package com.quiz.quizsystem.model;

import com.quiz.quizsystem.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="students")
public class Student {

	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="student_id")
    private Long id;

    @Column(name="student_name",unique = true)
    private String studentname;

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;   // ADMIN, STAFF, USER

    private String secretQuestion;

    private String secretAnswer;

    private boolean active = true;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id")
    private User staffId;
    
    
    public Student() {
		
	}

	public Student(Long id, String studentname, String password, Role role, String secretQuestion, String secretAnswer,
			boolean active, User staffId) {
	
		this.id = id;
		this.studentname = studentname;
		this.password = password;
		this.role = role;
		this.secretQuestion = secretQuestion;
		this.secretAnswer = secretAnswer;
		this.active = active;
		this.staffId = staffId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getStudentname() {
		return studentname;
	}

	public void setStudentname(String studentname) {
		this.studentname = studentname;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public String getSecretQuestion() {
		return secretQuestion;
	}

	public void setSecretQuestion(String secretQuestion) {
		this.secretQuestion = secretQuestion;
	}

	public String getSecretAnswer() {
		return secretAnswer;
	}

	public void setSecretAnswer(String secretAnswer) {
		this.secretAnswer = secretAnswer;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public User getStaffId() {
		return staffId;
	}

	public void setStaffId(User staffId) {
		this.staffId = staffId;
	}
}
