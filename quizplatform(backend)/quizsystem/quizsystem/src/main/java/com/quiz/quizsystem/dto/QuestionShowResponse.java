package com.quiz.quizsystem.dto;

import java.util.List;

public class QuestionShowResponse {
	
	private Long userid;
	
	private Long questionid;
	
	private String questionname;
	
	private List<String> options;

	public QuestionShowResponse(Long userid,Long questionid,String questionname, List<String> options) {
	
		this.userid=userid;
		this.questionid = questionid;
		this.questionname = questionname;
		this.options = options;
	}
	
	public QuestionShowResponse(Long userid,String questionname, List<String> options) {
		
		this.userid=userid;
		this.questionname = questionname;
		this.options = options;
	}

	public QuestionShowResponse() {
		
	}
	
	

	public Long getUserid() {
		return userid;
	}

	public void setUserid(Long userid) {
		this.userid = userid;
	}

	public String getQuestionname() {
		return questionname;
	}

	public void setQuestionname(String questionname) {
		this.questionname = questionname;
	}

	public List<String> getOptions() {
		return options;
	}

	public void setOptions(List<String> options) {
		this.options = options;
	}

	public Long getQuestionid() {
		return questionid;
	}

	public void setQuestionid(Long questionid) {
		this.questionid = questionid;
	}
	
	
	
	
	
	
}
