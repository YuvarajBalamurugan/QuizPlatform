package com.quiz.quizsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "result")
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User userId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "quiz_id")
    private Quiz quizId;
    private String userName;
    private Integer overallQuestions;
    private Integer attendedQuestions;
    private Integer correctCount;
    private Integer wrongCount;
    private Integer score;
    
    public Result(User userId, Quiz quizId, String userName, Integer overallQuestions, Integer attendedQuestions, Integer correctCount,
            Integer wrongCount, Integer score) {
        this.userId = userId;
        this.quizId = quizId;
        this.userName = userName;
        this.overallQuestions = overallQuestions;
        this.attendedQuestions = attendedQuestions;
        this.correctCount = correctCount;
        this.wrongCount = wrongCount;
        this.score = score;
    }
    
    public Result() {
        
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUserId() {
        return userId;
    }

    public void setUserId(User userId) {
        this.userId = userId;
    }

    public Quiz getQuizId() {
        return quizId;
    }

    public void setQuizId(Quiz quizId) {
        this.quizId = quizId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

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

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }
}
