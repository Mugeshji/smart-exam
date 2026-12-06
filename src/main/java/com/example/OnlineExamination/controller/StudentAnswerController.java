
package com.example.OnlineExamination.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.OnlineExamination.dto.AnswerRequest;
import com.example.OnlineExamination.entity.StudentAnswer;
import com.example.OnlineExamination.service.StudentAnswerService;

@RestController
@RequestMapping("/api/student-answers")
@CrossOrigin(origins = "http://localhost:5173")
public class StudentAnswerController {

    private final StudentAnswerService studentAnswerService;

    // Constructor Injection
    public StudentAnswerController(StudentAnswerService studentAnswerService) {
        this.studentAnswerService = studentAnswerService;
    }

    // 1. Save Student Answer
    @PostMapping
    public ResponseEntity<StudentAnswer> saveAnswer(
            @RequestBody AnswerRequest request) {

        StudentAnswer answer =
                studentAnswerService.saveAnswer(request);

        return new ResponseEntity<>(answer, HttpStatus.CREATED);
    }

    // 2. Get All Student Answers
    @GetMapping
    public ResponseEntity<List<StudentAnswer>> getAllAnswers() {

        List<StudentAnswer> answers =
                studentAnswerService.getAllAnswers();

        return ResponseEntity.ok(answers);
    }

    // 3. Get Answer By ID
    @GetMapping("/{studentAnswerId}")
    public ResponseEntity<StudentAnswer> getAnswerById(
            @PathVariable Integer studentAnswerId) {

        StudentAnswer answer =
                studentAnswerService.getAnswerById(studentAnswerId);

        return ResponseEntity.ok(answer);
    }

    // 4. Get Answers By Exam Attempt
    @GetMapping("/attempt/{attemptId}")
    public ResponseEntity<List<StudentAnswer>> getAnswersByAttempt(
            @PathVariable Integer attemptId) {

        List<StudentAnswer> answers =
                studentAnswerService.getAnswersByAttempt(attemptId);

        return ResponseEntity.ok(answers);
    }

    // 5. Get Answer By Attempt ID And Question ID
    @GetMapping("/attempt/{attemptId}/question/{questionId}")
    public ResponseEntity<StudentAnswer> getAnswerByAttemptAndQuestion(
            @PathVariable Integer attemptId,
            @PathVariable Integer questionId) {

        StudentAnswer answer =
                studentAnswerService.getAnswerByAttemptAndQuestion(
                        attemptId, questionId);

        return ResponseEntity.ok(answer);
    }

    // 6. Check Whether Answer Exists
    @GetMapping("/attempt/{attemptId}/question/{questionId}/exists")
    public ResponseEntity<Boolean> answerExists(
            @PathVariable Integer attemptId,
            @PathVariable Integer questionId) {

        boolean exists =
                studentAnswerService.answerExists(attemptId, questionId);

        return ResponseEntity.ok(exists);
    }

    // 7. Get Correct Answers
    @GetMapping("/attempt/{attemptId}/correct")
    public ResponseEntity<List<StudentAnswer>> getCorrectAnswers(
            @PathVariable Integer attemptId) {

        List<StudentAnswer> answers =
                studentAnswerService.getCorrectAnswers(attemptId);

        return ResponseEntity.ok(answers);
    }

    // 8. Get Incorrect Answers
    @GetMapping("/attempt/{attemptId}/incorrect")
    public ResponseEntity<List<StudentAnswer>> getIncorrectAnswers(
            @PathVariable Integer attemptId) {

        List<StudentAnswer> answers =
                studentAnswerService.getIncorrectAnswers(attemptId);

        return ResponseEntity.ok(answers);
    }

    // 9. Calculate Obtained Marks
    @GetMapping("/attempt/{attemptId}/marks")
    public ResponseEntity<Integer> calculateObtainedMarks(
            @PathVariable Integer attemptId) {

        Integer marks =
                studentAnswerService.calculateObtainedMarks(attemptId);

        return ResponseEntity.ok(marks);
    }

    // 10. Delete Student Answer
    @DeleteMapping("/{studentAnswerId}")
    public ResponseEntity<String> deleteAnswer(
            @PathVariable Integer studentAnswerId) {

        studentAnswerService.deleteAnswer(studentAnswerId);

        return ResponseEntity.ok("Student answer deleted successfully");
    }
}
