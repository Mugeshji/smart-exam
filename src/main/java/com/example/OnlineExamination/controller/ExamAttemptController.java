
package com.example.OnlineExamination.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.OnlineExamination.entity.ExamAttempt;
import com.example.OnlineExamination.service.ExamAttemptService;

@RestController
@RequestMapping("/api/exam-attempts")
@CrossOrigin(origins = "http://localhost:5173")
public class ExamAttemptController {

    private final ExamAttemptService examAttemptService;

    // Constructor Injection
    public ExamAttemptController(ExamAttemptService examAttemptService) {
        this.examAttemptService = examAttemptService;
    }

    // 1. Start Exam
    @PostMapping("/start")
    public ResponseEntity<ExamAttempt> startExam(
            @RequestParam Integer userId,
            @RequestParam Integer examId) {

        ExamAttempt attempt =
                examAttemptService.startExam(userId, examId);

        return new ResponseEntity<>(attempt, HttpStatus.CREATED);
    }

    // 2. Get All Exam Attempts
    @GetMapping
    public ResponseEntity<List<ExamAttempt>> getAllAttempts() {

        List<ExamAttempt> attempts =
                examAttemptService.getAllAttempts();

        return ResponseEntity.ok(attempts);
    }

    // 3. Get Exam Attempt By ID
    @GetMapping("/{attemptId}")
    public ResponseEntity<ExamAttempt> getAttemptById(
            @PathVariable Integer attemptId) {

        ExamAttempt attempt =
                examAttemptService.getAttemptById(attemptId);

        return ResponseEntity.ok(attempt);
    }

    // 4. Get Attempts By Student ID
    @GetMapping("/student/{userId}")
    public ResponseEntity<List<ExamAttempt>> getAttemptsByStudent(
            @PathVariable Integer userId) {

        List<ExamAttempt> attempts =
                examAttemptService.getAttemptsByStudent(userId);

        return ResponseEntity.ok(attempts);
    }

    // 5. Get Attempts By Exam ID
    @GetMapping("/exam/{examId}")
    public ResponseEntity<List<ExamAttempt>> getAttemptsByExam(
            @PathVariable Integer examId) {

        List<ExamAttempt> attempts =
                examAttemptService.getAttemptsByExam(examId);

        return ResponseEntity.ok(attempts);
    }

    // 6. Get Attempt By Student ID And Exam ID
    @GetMapping("/student/{userId}/exam/{examId}")
    public ResponseEntity<ExamAttempt> getAttemptByStudentAndExam(
            @PathVariable Integer userId,
            @PathVariable Integer examId) {

        ExamAttempt attempt =
                examAttemptService.getAttemptByStudentAndExam(userId, examId);

        return ResponseEntity.ok(attempt);
    }

    // 7. Get Attempts By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ExamAttempt>> getAttemptsByStatus(
            @PathVariable String status) {

        List<ExamAttempt> attempts =
                examAttemptService.getAttemptsByStatus(status);

        return ResponseEntity.ok(attempts);
    }

    // 8. Submit Exam
    @PutMapping("/{attemptId}/submit")
    public ResponseEntity<ExamAttempt> submitExam(
            @PathVariable Integer attemptId,
            @RequestParam Integer obtainedMarks) {

        ExamAttempt attempt =
                examAttemptService.submitExam(attemptId, obtainedMarks);

        return ResponseEntity.ok(attempt);
    }

    // 9. Delete Exam Attempt
    @DeleteMapping("/{attemptId}")
    public ResponseEntity<String> deleteAttempt(
            @PathVariable Integer attemptId) {

        examAttemptService.deleteAttempt(attemptId);

        return ResponseEntity.ok("Exam attempt deleted successfully");
    }
}
