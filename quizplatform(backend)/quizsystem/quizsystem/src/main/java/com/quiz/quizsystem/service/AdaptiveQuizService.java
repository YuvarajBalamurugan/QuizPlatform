package com.quiz.quizsystem.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.quiz.quizsystem.dto.AnswerDto;
import com.quiz.quizsystem.dto.QuestionShowResponse;
import com.quiz.quizsystem.model.Question;
import com.quiz.quizsystem.model.Quiz;
import com.quiz.quizsystem.model.Result;
import com.quiz.quizsystem.model.User;
import com.quiz.quizsystem.repository.QuestionRepository;
import com.quiz.quizsystem.repository.QuizRepository;
import com.quiz.quizsystem.repository.ResultRepository;
import com.quiz.quizsystem.repository.UserRepository;

@Service
public class AdaptiveQuizService {

    private final QuizRepository quizRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final ResultRepository resultRepository;

    // ===== In-memory attempt state (per user + quiz) =====
    private final Map<String, List<Long>> askedQuestions = new HashMap<>();
    private final Map<String, Integer> scoreMap = new HashMap<>();
    private final Map<String, Integer> correctMap = new HashMap<>();
    private final Map<String, Integer> wrongMap = new HashMap<>();
    private final Map<String, Set<Long>> scoredQuestions = new HashMap<>();

    public AdaptiveQuizService(
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            UserRepository userRepository,ResultRepository resultRepository) {

        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
        this.resultRepository=resultRepository;
    }

    // =============================
    // 1️⃣ Start Quiz Attempt
    // =============================
    public QuestionShowResponse startAttempt(Long quizId, Long userId) {

        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Quiz not found"));

        List<Question> questions = questionRepository.findByQuizId(quiz);

        if (questions.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No questions found for this quiz");
        }

        String key = attemptKey(userId, quizId);

        // reset attempt
        askedQuestions.put(key, new ArrayList<>());
        scoreMap.put(key, 0);
        correctMap.put(key, 0);
        wrongMap.put(key, 0);
        scoredQuestions.put(key, new HashSet<>());

        // first question (can be EASY or first in DB)
        Question first = questions.get(0);
        askedQuestions.get(key).add(first.getQuestionId());

        return new QuestionShowResponse(
                userId,
                first.getQuestionId(),
                first.getQuestionText(),
                first.getOptions()
        );
    }

    // =============================
    // 2️⃣ Get Next Adaptive Question
    // =============================
    public QuestionShowResponse getNextQuestion(AnswerDto answer, Long userId) {

        Question previous = questionRepository.findById(answer.getQuestionId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));

        Long quizId = previous.getQuizId().getQuizId();
        String key = attemptKey(userId, quizId);

        List<Long> asked = askedQuestions.get(key);
        if (asked == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Quiz not started");
        }

        evaluateAnswer(previous, answer, key);

        List<Question> allQuestions =
                questionRepository.findByQuizId(previous.getQuizId());

        // Preferred difficulty
        String preferredDifficulty =
                decideNextDifficulty(previous.getDifficultyLevel(), 
                    previous.getCorrectAnswer().equals(answer.getSelectedOption()));

        // Try preferred difficulty
        Question next =
                findUnaskedQuestion(allQuestions, asked, preferredDifficulty);

        // 🔁 Fallback: ensure every question is attended
        if (next == null) {
            for (String level : List.of("EASY", "MEDIUM", "HARD")) {
                next = findUnaskedQuestion(allQuestions, asked, level);
                if (next != null) break;
            }
        }

        // Quiz finished
        if (next == null) {
            return null;
        }

        asked.add(next.getQuestionId());

        return new QuestionShowResponse(
                userId,
                next.getQuestionId(),
                next.getQuestionText(),
                next.getOptions()
        );
    }

    // =============================
    // 3️⃣ Submit Quiz Result
    // =============================
    public Result submitAnswer(AnswerDto answer, Long userId) {

        Question last = questionRepository.findById(answer.getQuestionId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));

        Long quizId = last.getQuizId().getQuizId();
        String key = attemptKey(userId, quizId);

        // Evaluate the final answer before saving results
        evaluateAnswer(last, answer, key);

        int attendedQuestionsCount = askedQuestions.get(key).size();
        int overallQuestionsCount = questionRepository.findByQuizId(last.getQuizId()).size();
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        Result result = new Result(
                user,
                last.getQuizId(),
                user.getUsername(),
                overallQuestionsCount,
                attendedQuestionsCount,
                correctMap.get(key),
                wrongMap.get(key),
                scoreMap.get(key)
        );
        
        // Clean up maps after submission (reset per attempt)
        askedQuestions.remove(key);
        scoreMap.remove(key);
        correctMap.remove(key);
        wrongMap.remove(key);
        scoredQuestions.remove(key);

        return resultRepository.save(result);
    }

    private void evaluateAnswer(Question question, AnswerDto answer, String key) {
        Set<Long> scored = scoredQuestions.get(key);
        if (scored == null) {
            scored = new HashSet<>();
            scoredQuestions.put(key, scored);
        }

        // Only evaluate if not already scored in this attempt
        if (!scored.contains(question.getQuestionId())) {
            boolean isCorrect = question.getCorrectAnswer().equalsIgnoreCase(answer.getSelectedOption());

            if (isCorrect) {
                correctMap.put(key, correctMap.getOrDefault(key, 0) + 1);
                scoreMap.put(key, scoreMap.getOrDefault(key, 0) + question.getPoint());
            } else {
                wrongMap.put(key, wrongMap.getOrDefault(key, 0) + 1);
            }
            scored.add(question.getQuestionId());
        }
    }

    // =============================
    // 🔧 Helper Methods
    // =============================
    private String attemptKey(Long userId, Long quizId) {
        return userId + "_" + quizId;
    }

    private Question findUnaskedQuestion(
            List<Question> questions,
            List<Long> askedIds,
            String difficulty) {

        for (Question q : questions) {
            if (q.getDifficultyLevel().equalsIgnoreCase(difficulty)
                    && !askedIds.contains(q.getQuestionId())) {
                return q;
            }
        }
        return null;
    }

    private String decideNextDifficulty(String current, boolean correct) {

        if (correct) {
            if (current.equalsIgnoreCase("EASY")) return "MEDIUM";
            if (current.equalsIgnoreCase("MEDIUM")) return "HARD";
            return "HARD";
        } else {
            if (current.equalsIgnoreCase("HARD")) return "MEDIUM";
            return "EASY";
        }
    }
}
