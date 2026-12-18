
package com.example.OnlineExamination.service;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import com.example.OnlineExamination.dto.QuestionRequest;
import com.example.OnlineExamination.dto.QuestionResponse;
import com.example.OnlineExamination.entity.Question;
import com.example.OnlineExamination.repository.QuestionRepository;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    // 1. Add Question
    @CacheEvict(value = {"allQuestions", "questionById", "searchQuestions"},
                allEntries = true)
    public QuestionResponse addQuestion(QuestionRequest request) {

        validateQuestionRequest(request);

        Question question = new Question();

        question.setQuestion(request.getQuestion());
        question.setOptionA(request.getOptionA());
        question.setOptionB(request.getOptionB());
        question.setOptionC(request.getOptionC());
        question.setOptionD(request.getOptionD());
        question.setAnswer(request.getAnswer().toUpperCase());

        Question savedQuestion = questionRepository.save(question);

        return convertToResponse(savedQuestion);
    }

    // 2. Get All Questions
    @Cacheable(value = "allQuestions")
    public List<QuestionResponse> getAllQuestions() {

        System.out.println("Fetching all questions from PostgreSQL");

        return questionRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // 3. Get Question By ID
    @Cacheable(value = "questionById", key = "#questionId")
    public QuestionResponse getQuestionById(Integer questionId) {

        System.out.println("Fetching question from PostgreSQL: " + questionId);

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        return convertToResponse(question);
    }

    // 4. Search Questions By Text
    @Cacheable(value = "searchQuestions", key = "#keyword")
    public List<QuestionResponse> searchQuestions(String keyword) {

        return questionRepository.findByQuestionContaining(keyword)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // 5. Get Questions By Correct Answer
    public List<QuestionResponse> getQuestionsByAnswer(String answer) {

        return questionRepository.findByAnswer(answer.toUpperCase())
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // 6. Update Question
    @CacheEvict(value = {"allQuestions", "questionById", "searchQuestions"},
                allEntries = true)
    public QuestionResponse updateQuestion(
            Integer questionId, QuestionRequest request) {

        validateQuestionRequest(request);

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        question.setQuestion(request.getQuestion());
        question.setOptionA(request.getOptionA());
        question.setOptionB(request.getOptionB());
        question.setOptionC(request.getOptionC());
        question.setOptionD(request.getOptionD());
        question.setAnswer(request.getAnswer().toUpperCase());

        Question updatedQuestion = questionRepository.save(question);

        return convertToResponse(updatedQuestion);
    }

    // 7. Delete Question
    @CacheEvict(value = {"allQuestions", "questionById", "searchQuestions"},
                allEntries = true)
    public void deleteQuestion(Integer questionId) {

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        questionRepository.delete(question);
    }

    // 8. Check Whether Question Exists
    public boolean questionExists(Integer questionId) {

        return questionRepository.existsById(questionId);
    }

    // 9. Convert Entity Into DTO
    private QuestionResponse convertToResponse(Question question) {

        return new QuestionResponse(
                question.getId(),
                question.getQuestion(),
                question.getOptionA(),
                question.getOptionB(),
                question.getOptionC(),
                question.getOptionD()
        );
    }

    // 10. Validate Question Details
    private void validateQuestionRequest(QuestionRequest request) {

        if (request == null) {
            throw new RuntimeException("Question details cannot be empty");
        }

        if (request.getQuestion() == null
                || request.getQuestion().isBlank()) {
            throw new RuntimeException("Question text is required");
        }

        if (request.getOptionA() == null || request.getOptionA().isBlank()
                || request.getOptionB() == null || request.getOptionB().isBlank()
                || request.getOptionC() == null || request.getOptionC().isBlank()
                || request.getOptionD() == null || request.getOptionD().isBlank()) {
            throw new RuntimeException("All four options are required");
        }

        if (request.getAnswer() == null
                || request.getAnswer().isBlank()) {
            throw new RuntimeException("Correct answer is required");
        }

        String answer = request.getAnswer().toUpperCase();

        if (!answer.equals("A") && !answer.equals("B")
                && !answer.equals("C") && !answer.equals("D")) {
            throw new RuntimeException("Answer must be A, B, C or D");
        }
    }
}
