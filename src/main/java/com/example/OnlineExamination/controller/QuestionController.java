
package com.example.OnlineExamination.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.OnlineExamination.dto.QuestionRequest;
import com.example.OnlineExamination.dto.QuestionResponse;
import com.example.OnlineExamination.service.QuestionService;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "http://localhost:5173")
public class QuestionController {

    private final QuestionService questionService;

    // Constructor Injection
    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    // 1. Add Question
    @PostMapping
    public ResponseEntity<QuestionResponse> addQuestion(
            @RequestBody QuestionRequest request) {

        QuestionResponse response =
                questionService.addQuestion(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // 2. Get All Questions
    @GetMapping
    public ResponseEntity<List<QuestionResponse>> getAllQuestions() {

        List<QuestionResponse> questions =
                questionService.getAllQuestions();

        return ResponseEntity.ok(questions);
    }

    // 3. Get Question By ID
    @GetMapping("/{questionId}")
    public ResponseEntity<QuestionResponse> getQuestionById(
            @PathVariable Integer questionId) {

        QuestionResponse response =
                questionService.getQuestionById(questionId);

        return ResponseEntity.ok(response);
    }

    // 4. Search Questions By Text
    @GetMapping("/search")
    public ResponseEntity<List<QuestionResponse>> searchQuestions(
            @RequestParam String keyword) {

        List<QuestionResponse> questions =
                questionService.searchQuestions(keyword);

        return ResponseEntity.ok(questions);
    }

    // 5. Get Questions By Correct Answer
    @GetMapping("/answer/{answer}")
    public ResponseEntity<List<QuestionResponse>> getQuestionsByAnswer(
            @PathVariable String answer) {

        List<QuestionResponse> questions =
                questionService.getQuestionsByAnswer(answer);

        return ResponseEntity.ok(questions);
    }

    // 6. Update Question
    @PutMapping("/{questionId}")
    public ResponseEntity<QuestionResponse> updateQuestion(
            @PathVariable Integer questionId,
            @RequestBody QuestionRequest request) {

        QuestionResponse response =
                questionService.updateQuestion(questionId, request);

        return ResponseEntity.ok(response);
    }

    // 7. Delete Question
    @DeleteMapping("/{questionId}")
    public ResponseEntity<String> deleteQuestion(
            @PathVariable Integer questionId) {

        questionService.deleteQuestion(questionId);

        return ResponseEntity.ok("Question deleted successfully");
    }

    // 8. Check Whether Question Exists
    @GetMapping("/{questionId}/exists")
    public ResponseEntity<Boolean> questionExists(
            @PathVariable Integer questionId) {

        boolean exists = questionService.questionExists(questionId);

        return ResponseEntity.ok(exists);
    }
}
