
package com.example.OnlineExamination.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.OnlineExamination.dto.ExamRequest;
import com.example.OnlineExamination.dto.ExamResponse;
import com.example.OnlineExamination.service.ExamService;

@RestController
@RequestMapping("/api/exams")
@CrossOrigin(origins = "http://localhost:5173")
public class ExamController {

    private final ExamService examService;

    // Constructor Injection
    public ExamController(ExamService examService) {
        this.examService = examService;
    }

    // 1. Add Exam
    @PostMapping
    public ResponseEntity<ExamResponse> addExam(
            @RequestBody ExamRequest request) {

        ExamResponse response = examService.addExam(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 2. Get All Exams
    @GetMapping
    public ResponseEntity<List<ExamResponse>> getAllExams() {

        List<ExamResponse> exams = examService.getAllExams();

        return ResponseEntity.ok(exams);
    }

    // 3. Get Exam By ID
    @GetMapping("/{examId}")
    public ResponseEntity<ExamResponse> getExamById(
            @PathVariable Integer examId) {

        ExamResponse response = examService.getExamById(examId);

        return ResponseEntity.ok(response);
    }

    // 4. Get Exams By Title
    @GetMapping("/title/{examTitle}")
    public ResponseEntity<List<ExamResponse>> getExamsByTitle(
            @PathVariable String examTitle) {

        List<ExamResponse> exams =
                examService.getExamsByTitle(examTitle);

        return ResponseEntity.ok(exams);
    }

    // 5. Get Exams By Subject
    @GetMapping("/subject/{subject}")
    public ResponseEntity<List<ExamResponse>> getExamsBySubject(
            @PathVariable String subject) {

        List<ExamResponse> exams =
                examService.getExamsBySubject(subject);

        return ResponseEntity.ok(exams);
    }

    // 6. Get Exams By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ExamResponse>> getExamsByStatus(
            @PathVariable String status) {

        List<ExamResponse> exams =
                examService.getExamsByStatus(status);

        return ResponseEntity.ok(exams);
    }

    // 7. Update Exam
    @PutMapping("/{examId}")
    public ResponseEntity<ExamResponse> updateExam(
            @PathVariable Integer examId,
            @RequestBody ExamRequest request) {

        ExamResponse response =
                examService.updateExam(examId, request);

        return ResponseEntity.ok(response);
    }

    // 8. Delete Exam
    @DeleteMapping("/{examId}")
    public ResponseEntity<String> deleteExam(
            @PathVariable Integer examId) {

        examService.deleteExam(examId);

        return ResponseEntity.ok("Exam deleted successfully");
    }

    // 9. Check Whether Exam Exists
    @GetMapping("/{examId}/exists")
    public ResponseEntity<Boolean> examExists(
            @PathVariable Integer examId) {

        boolean exists = examService.examExists(examId);

        return ResponseEntity.ok(exists);
    }
}
