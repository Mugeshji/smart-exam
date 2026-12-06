
package com.example.OnlineExamination.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.OnlineExamination.dto.AnswerRequest;
import com.example.OnlineExamination.entity.ExamAttempt;
import com.example.OnlineExamination.entity.ExamQuestion;
import com.example.OnlineExamination.entity.Question;
import com.example.OnlineExamination.entity.StudentAnswer;
import com.example.OnlineExamination.repository.ExamAttemptRepository;
import com.example.OnlineExamination.repository.ExamQuestionRepository;
import com.example.OnlineExamination.repository.StudentAnswerRepository;

@Service
public class StudentAnswerService {

    private final StudentAnswerRepository studentAnswerRepository;
    private final ExamAttemptRepository examAttemptRepository;
    private final ExamQuestionRepository examQuestionRepository;

    // Constructor Injection
    public StudentAnswerService(
            StudentAnswerRepository studentAnswerRepository,
            ExamAttemptRepository examAttemptRepository,
            ExamQuestionRepository examQuestionRepository) {

        this.studentAnswerRepository = studentAnswerRepository;
        this.examAttemptRepository = examAttemptRepository;
        this.examQuestionRepository = examQuestionRepository;
    }

    // 1. Save Student Answer
    @Transactional
    public StudentAnswer saveAnswer(AnswerRequest request) {

        validateAnswerRequest(request);

        ExamAttempt attempt = examAttemptRepository
                .findById(request.getAttemptId())
                .orElseThrow(() -> new RuntimeException("Exam attempt not found"));

        if (!"IN_PROGRESS".equals(attempt.getStatus())) {
            throw new RuntimeException("Exam is not in progress");
        }

        ExamQuestion examQuestion = examQuestionRepository
                .findByExamExamIdAndQuestionId(
                        attempt.getExam().getExamId(),
                        request.getQuestionId())
                .orElseThrow(() -> new RuntimeException(
                        "Question does not belong to this exam"));

        Question question = examQuestion.getQuestion();

        String selectedOption = request.getSelectedOption().trim().toUpperCase();

        // Check whether an answer already exists
        StudentAnswer studentAnswer = studentAnswerRepository
                .findByExamAttemptAttemptIdAndQuestionId(
                        request.getAttemptId(),
                        request.getQuestionId())
                .orElseGet(StudentAnswer::new);

        // Set answer details
        studentAnswer.setExamAttempt(attempt);
        studentAnswer.setQuestion(question);
        studentAnswer.setSelectedOption(selectedOption);

        // Evaluate answer on backend
        boolean correct = selectedOption.equalsIgnoreCase(question.getAnswer());

        studentAnswer.setIsCorrect(correct);

        // Award marks only if the answer is correct
        studentAnswer.setMarksAwarded(
                correct ? examQuestion.getMarks() : 0);

        return studentAnswerRepository.save(studentAnswer);
    }

    // 2. Get All Student Answers
    public List<StudentAnswer> getAllAnswers() {

        return studentAnswerRepository.findAll();
    }

    // 3. Get Answer By ID
    public StudentAnswer getAnswerById(Integer studentAnswerId) {

        return studentAnswerRepository.findById(studentAnswerId)
                .orElseThrow(() -> new RuntimeException("Student answer not found"));
    }

    // 4. Get All Answers By Exam Attempt ID
    public List<StudentAnswer> getAnswersByAttempt(Integer attemptId) {

        if (!examAttemptRepository.existsById(attemptId)) {
            throw new RuntimeException("Exam attempt not found");
        }

        return studentAnswerRepository
                .findByExamAttemptAttemptId(attemptId);
    }

    // 5. Get Answer By Attempt ID And Question ID
    public StudentAnswer getAnswerByAttemptAndQuestion(
            Integer attemptId, Integer questionId) {

        return studentAnswerRepository
                .findByExamAttemptAttemptIdAndQuestionId(
                        attemptId, questionId)
                .orElseThrow(() -> new RuntimeException("Answer not found"));
    }

    // 6. Check Whether Answer Exists
    public boolean answerExists(Integer attemptId, Integer questionId) {

        return studentAnswerRepository
                .existsByExamAttemptAttemptIdAndQuestionId(
                        attemptId, questionId);
    }

    // 7. Get Correct Answers By Attempt ID
    public List<StudentAnswer> getCorrectAnswers(Integer attemptId) {

        return getAnswersByAttempt(attemptId)
                .stream()
                .filter(answer -> Boolean.TRUE.equals(answer.getIsCorrect()))
                .toList();
    }

    // 8. Get Incorrect Answers By Attempt ID
    public List<StudentAnswer> getIncorrectAnswers(Integer attemptId) {

        return getAnswersByAttempt(attemptId)
                .stream()
                .filter(answer -> Boolean.FALSE.equals(answer.getIsCorrect()))
                .toList();
    }

    // 9. Calculate Obtained Marks
    public Integer calculateObtainedMarks(Integer attemptId) {

        List<StudentAnswer> answers = getAnswersByAttempt(attemptId);

        return answers.stream()
                .mapToInt(StudentAnswer::getMarksAwarded)
                .sum();
    }

    // 10. Delete Student Answer
    @Transactional
    public void deleteAnswer(Integer studentAnswerId) {

        StudentAnswer answer = studentAnswerRepository
                .findById(studentAnswerId)
                .orElseThrow(() -> new RuntimeException("Student answer not found"));

        if (!"IN_PROGRESS".equals(answer.getExamAttempt().getStatus())) {
            throw new RuntimeException("Cannot delete answer after exam submission");
        }

        studentAnswerRepository.delete(answer);
    }

    // 11. Validate Answer Request
    private void validateAnswerRequest(AnswerRequest request) {

        if (request == null) {
            throw new RuntimeException("Answer details cannot be empty");
        }

        if (request.getAttemptId() == null) {
            throw new RuntimeException("Attempt ID is required");
        }

        if (request.getQuestionId() == null) {
            throw new RuntimeException("Question ID is required");
        }

        if (request.getSelectedOption() == null
                || request.getSelectedOption().isBlank()) {
            throw new RuntimeException("Selected option is required");
        }

        String option = request.getSelectedOption().trim().toUpperCase();

        if (!option.equals("A") && !option.equals("B")
                && !option.equals("C") && !option.equals("D")) {
            throw new RuntimeException("Selected option must be A, B, C or D");
        }
    }
}
