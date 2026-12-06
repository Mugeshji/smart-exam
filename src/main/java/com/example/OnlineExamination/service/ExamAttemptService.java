
package com.example.OnlineExamination.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.OnlineExamination.entity.Exam;
import com.example.OnlineExamination.entity.ExamAttempt;
import com.example.OnlineExamination.entity.User;

import com.example.OnlineExamination.repository.ExamAttemptRepository;
import com.example.OnlineExamination.repository.ExamRepository;
import com.example.OnlineExamination.repository.UserRepository;

@Service
public class ExamAttemptService {

    private final ExamAttemptRepository examAttemptRepository;
    private final ExamRepository examRepository;
    private final UserRepository userRepository;

    // Constructor Injection
    public ExamAttemptService(
            ExamAttemptRepository examAttemptRepository,
            ExamRepository examRepository,
            UserRepository userRepository) {

        this.examAttemptRepository = examAttemptRepository;
        this.examRepository = examRepository;
        this.userRepository = userRepository;
    }

    // 1. Start Exam
    public ExamAttempt startExam(Integer userId, Integer examId) {

        User student = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        boolean alreadyAttempted =
                examAttemptRepository.existsByStudentUserIdAndExamExamId(
                        userId, examId);

        if (alreadyAttempted) {
            throw new RuntimeException("Student has already attempted this exam");
        }

        ExamAttempt attempt = new ExamAttempt();

        attempt.setStudent(student);
        attempt.setExam(exam);
        attempt.setStartedAt(LocalDateTime.now());
        attempt.setStatus("IN_PROGRESS");
        attempt.setObtainedMarks(0);

        return examAttemptRepository.save(attempt);
    }

    // 2. Get All Exam Attempts
    public List<ExamAttempt> getAllAttempts() {

        return examAttemptRepository.findAll();
    }

    // 3. Get Exam Attempt By ID
    public ExamAttempt getAttemptById(Integer attemptId) {

        return examAttemptRepository.findById(attemptId)
                .orElseThrow(() -> new RuntimeException("Exam attempt not found"));
    }

    // 4. Get All Attempts By Student ID
    public List<ExamAttempt> getAttemptsByStudent(Integer userId) {

        return examAttemptRepository.findByStudentUserId(userId);
    }

    // 5. Get All Attempts By Exam ID
    public List<ExamAttempt> getAttemptsByExam(Integer examId) {

        return examAttemptRepository.findByExamExamId(examId);
    }

    // 6. Get Attempt By Student ID And Exam ID
    public ExamAttempt getAttemptByStudentAndExam(
            Integer userId, Integer examId) {

        return examAttemptRepository
                .findByStudentUserIdAndExamExamId(userId, examId)
                .orElseThrow(() -> new RuntimeException("Exam attempt not found"));
    }

    // 7. Get Attempts By Status
    public List<ExamAttempt> getAttemptsByStatus(String status) {

        return examAttemptRepository.findByStatus(status);
    }

    // 8. Submit Exam
    @Transactional
    public ExamAttempt submitExam(Integer attemptId, Integer obtainedMarks) {

        ExamAttempt attempt = examAttemptRepository.findById(attemptId)
                .orElseThrow(() -> new RuntimeException("Exam attempt not found"));

        if ("SUBMITTED".equals(attempt.getStatus())) {
            throw new RuntimeException("Exam has already been submitted");
        }

        if (obtainedMarks == null || obtainedMarks < 0
                || obtainedMarks > attempt.getExam().getTotalMarks()) {
            throw new RuntimeException("Invalid obtained marks");
        }

        attempt.setObtainedMarks(obtainedMarks);
        attempt.setSubmittedAt(LocalDateTime.now());
        attempt.setStatus("SUBMITTED");

        return examAttemptRepository.save(attempt);
    }

    // 9. Delete Exam Attempt
    public void deleteAttempt(Integer attemptId) {

        ExamAttempt attempt = examAttemptRepository.findById(attemptId)
                .orElseThrow(() -> new RuntimeException("Exam attempt not found"));

        examAttemptRepository.delete(attempt);
    }
}
