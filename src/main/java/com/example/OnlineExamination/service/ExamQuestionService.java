
package com.example.OnlineExamination.service;

import java.util.List;
import java.util.Map;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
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

    public ExamQuestionService(
            ExamQuestionRepository examQuestionRepository,
            ExamRepository examRepository,
            QuestionRepository questionRepository) {

        this.examQuestionRepository = examQuestionRepository;
        this.examRepository = examRepository;
        this.questionRepository = questionRepository;
    }

    // 1. Add Question To Exam
    @CacheEvict(value = "examQuestions", allEntries = true)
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
            throw new RuntimeException(
                    "Question is already assigned to this exam");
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

    // 4. Student-Facing Exam Questions With Redis Caching
    @Cacheable(value = "examQuestions", key = "#examId")
    public List<Map<String, Object>> getStudentQuestionsByExam(
            Integer examId) {

        System.out.println(
                "Fetching exam questions from PostgreSQL for exam: " + examId);

        return examQuestionRepository.findByExamExamId(examId)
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
    }

    // 5. Get Exams By Question ID
    public List<ExamQuestion> getExamsByQuestion(Integer questionId) {
        return examQuestionRepository.findByQuestionId(questionId);
    }

    // 6. Get Specific Question From Exam
    public ExamQuestion getExamQuestion(
            Integer examId, Integer questionId) {

        return examQuestionRepository
                .findByExamExamIdAndQuestionId(examId, questionId)
                .orElseThrow(() -> new RuntimeException(
                        "Question is not assigned to this exam"));
    }

    // 7. Update Question Marks
    @CacheEvict(value = "examQuestions", allEntries = true)
    public ExamQuestion updateQuestionMarks(
            Integer examId, Integer questionId, Integer marks) {

        ExamQuestion examQuestion = getExamQuestion(examId, questionId);

        if (marks == null || marks <= 0) {
            throw new RuntimeException(
                    "Marks must be greater than zero");
        }

        examQuestion.setMarks(marks);

        return examQuestionRepository.save(examQuestion);
    }

    // 8. Delete Question From Exam
    @CacheEvict(value = "examQuestions", allEntries = true)
    public void removeQuestionFromExam(
            Integer examId, Integer questionId) {

        ExamQuestion examQuestion = getExamQuestion(examId, questionId);

        examQuestionRepository.delete(examQuestion);
    }

    // 9. Check Whether Question Exists In Exam
    public boolean questionExistsInExam(
            Integer examId, Integer questionId) {

        return examQuestionRepository
                .existsByExamExamIdAndQuestionId(examId, questionId);
    }

    // 10. Get Total Marks Of An Exam
    public Integer getTotalQuestionMarks(Integer examId) {

        List<ExamQuestion> examQuestions =
                examQuestionRepository.findByExamExamId(examId);

        return examQuestions.stream()
                .mapToInt(ExamQuestion::getMarks)
                .sum();
    }
}
