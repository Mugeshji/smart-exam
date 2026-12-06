package com.example.OnlineExamination.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import com.example.OnlineExamination.entity.Exam;
import com.example.OnlineExamination.entity.ExamQuestion;
import com.example.OnlineExamination.entity.Question;
import com.example.OnlineExamination.repository.ExamQuestionRepository;
import com.example.OnlineExamination.repository.ExamRepository;
import com.example.OnlineExamination.repository.QuestionRepository;

@RestController
@RequestMapping("/api/exam-questions")
@CrossOrigin(origins = "http://localhost:5173")
public class ExamQuestionController {

    private final ExamQuestionRepository examQuestionRepository;
    private final ExamRepository examRepository;
    private final QuestionRepository questionRepository;

    public ExamQuestionController(
            ExamQuestionRepository examQuestionRepository,
            ExamRepository examRepository,
            QuestionRepository questionRepository) {
        this.examQuestionRepository = examQuestionRepository;
        this.examRepository = examRepository;
        this.questionRepository = questionRepository;
    }

    // 1. Get all questions assigned to an exam (without exposing answer)
    @GetMapping("/exam/{examId}")
    public ResponseEntity<List<Map<String, Object>>> getByExam(
            @PathVariable Integer examId) {

        List<Map<String, Object>> result = examQuestionRepository
                .findByExamExamId(examId)
                .stream()
                .map(eq -> {
                    Question q = eq.getQuestion();
                    return Map.<String, Object>of(
                            "questionId", q.getId(),
                            "question", q.getQuestion(),
                            "optionA", q.getOptionA(),
                            "optionB", q.getOptionB(),
                            "optionC", q.getOptionC(),
                            "optionD", q.getOptionD(),
                            "marks", eq.getMarks()
                    );
                })
                .toList();

        return ResponseEntity.ok(result);
    }

    // 2. Assign a question with marks to an exam
    @PostMapping
    public ResponseEntity<String> assignQuestion(
            @RequestParam Integer examId,
            @RequestParam Integer questionId,
            @RequestParam(defaultValue = "1") Integer marks) {

        if (examQuestionRepository.existsByExamExamIdAndQuestionId(examId, questionId)) {
            throw new RuntimeException("Question is already assigned to this exam");
        }

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        ExamQuestion eq = new ExamQuestion();
        eq.setExam(exam);
        eq.setQuestion(question);
        eq.setMarks(marks);

        examQuestionRepository.save(eq);
        return new ResponseEntity<>("Question assigned to exam", HttpStatus.CREATED);
    }

    // 3. Remove a question from an exam
    @DeleteMapping("/exam/{examId}/question/{questionId}")
    @Transactional
    public ResponseEntity<String> removeQuestion(
            @PathVariable Integer examId,
            @PathVariable Integer questionId) {

        examQuestionRepository.deleteByExamExamIdAndQuestionId(examId, questionId);
        return ResponseEntity.ok("Question removed from exam");
    }
}