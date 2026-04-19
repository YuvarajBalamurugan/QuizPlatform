package com.quiz.quizsystem.dto;



public class ResultResponseDTO {

    private Long id;
    private Long userId;
    private Long quizId;
    private String userName;
    private String quizName;

    public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
    public String getQuizName() {
        return quizName;
    }
    public void setQuizName(String quizName) {
        this.quizName = quizName;
    }
    private Integer overallQuestions;
    private Integer attendedQuestions;
    private Integer correctCount;
    private Integer wrongCount;
    private Integer score;

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getQuizId() { return quizId; }
    public void setQuizId(Long quizId) { this.quizId = quizId; }

    public Integer getOverallQuestions() {
        return overallQuestions;
    }

    public void setOverallQuestions(Integer overallQuestions) {
        this.overallQuestions = overallQuestions;
    }

    public Integer getAttendedQuestions() {
        return attendedQuestions;
    }

    public void setAttendedQuestions(Integer attendedQuestions) {
        this.attendedQuestions = attendedQuestions;
    }

    public Integer getCorrectCount() {
        return correctCount;
    }

    public void setCorrectCount(Integer correctCount) {
        this.correctCount = correctCount;
    }

    public Integer getWrongCount() {
        return wrongCount;
    }

    public void setWrongCount(Integer wrongCount) {
        this.wrongCount = wrongCount;
    }
}