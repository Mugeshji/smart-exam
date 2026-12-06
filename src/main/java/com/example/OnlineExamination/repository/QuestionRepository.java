
package com.example.OnlineExamination.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.OnlineExamination.entity.Question;

public interface QuestionRepository extends JpaRepository<Question, Integer> {

    // Find questions using question text
    List<Question> findByQuestionContaining(String question);

    // Find questions based on correct answer
    List<Question> findByAnswer(String answer);

    // Find questions using option A
    List<Question> findByOptionA(String optionA);

    // Find questions using option B
    List<Question> findByOptionB(String optionB);

    // Check whether a question exists
    boolean existsByQuestion(String question);
}
