
package com.example.OnlineExamination.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.OnlineExamination.entity.Exam;
import com.example.OnlineExamination.entity.ExamQuestion;
import com.example.OnlineExamination.entity.Question;

import com.example.OnlineExamination.repository.ExamQuestionRepository;
import com.example.OnlineExamination.repository.ExamRepository;
import com.example.OnlineExamination.repository.QuestionRepository;

@Service
public class ExamQuestionService {

    private final ExamQuestionRepository examQuestionRepository;
    private final ExamRepository examRepository;
    private final QuestionRepository questionRepository;

    // Constructor Injection
    public ExamQuestionService(
            ExamQuestionRepository examQuestionRepository,
            ExamRepository examRepository,
            QuestionRepository questionRepository) {

        this.examQuestionRepository = examQuestionRepository;
        this.examRepository = examRepository;
        this.questionRepository = questionRepository;
    }

    // 1. Add Question To Exam
    public ExamQuestion addQuestionToExam(
            Integer examId, Integer questionId, Integer marks) {

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        if (marks == null || marks <= 0) {
            throw new RuntimeException("Marks must be greater than zero");
        }

        boolean alreadyExists =
                examQuestionRepository.existsByExamExamIdAndQuestionId(
                        examId, questionId);

        if (alreadyExists) {
            throw new RuntimeException("Question is already assigned to this exam");
        }

        ExamQuestion examQuestion = new ExamQuestion();

        examQuestion.setExam(exam);
        examQuestion.setQuestion(question);
        examQuestion.setMarks(marks);

        return examQuestionRepository.save(examQuestion);
    }

    // 2. Get All Exam Questions
    public List<ExamQuestion> getAllExamQuestions() {

        return examQuestionRepository.findAll();
    }

    // 3. Get Questions By Exam ID
    public List<ExamQuestion> getQuestionsByExam(Integer examId) {

        return examQuestionRepository.findByExamExamId(examId);
    }

    // 4. Get Exams By Question ID
    public List<ExamQuestion> getExamsByQuestion(Integer questionId) {

        return examQuestionRepository.findByQuestionId(questionId);
    }

    // 5. Get Specific Question From Exam
    public ExamQuestion getExamQuestion(
            Integer examId, Integer questionId) {

        return examQuestionRepository
                .findByExamExamIdAndQuestionId(examId, questionId)
                .orElseThrow(() -> new RuntimeException(
                        "Question is not assigned to this exam"));
    }

    // 6. Update Question Marks
    public ExamQuestion updateQuestionMarks(
            Integer examId, Integer questionId, Integer marks) {

        ExamQuestion examQuestion = getExamQuestion(examId, questionId);

        if (marks == null || marks <= 0) {
            throw new RuntimeException("Marks must be greater than zero");
        }

        examQuestion.setMarks(marks);

        return examQuestionRepository.save(examQuestion);
    }

    // 7. Delete Question From Exam
    public void removeQuestionFromExam(
            Integer examId, Integer questionId) {

        ExamQuestion examQuestion = getExamQuestion(examId, questionId);

        examQuestionRepository.delete(examQuestion);
    }

    // 8. Check Whether Question Exists In Exam
    public boolean questionExistsInExam(
            Integer examId, Integer questionId) {

        return examQuestionRepository
                .existsByExamExamIdAndQuestionId(examId, questionId);
    }

    // 9. Get Total Marks Of An Exam
    public Integer getTotalQuestionMarks(Integer examId) {

        List<ExamQuestion> examQuestions =
                examQuestionRepository.findByExamExamId(examId);

        return examQuestions.stream()
                .mapToInt(ExamQuestion::getMarks)
                .sum();
    }
}
