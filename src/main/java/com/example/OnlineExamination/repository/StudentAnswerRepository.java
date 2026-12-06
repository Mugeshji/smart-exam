
package com.example.OnlineExamination.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.OnlineExamination.entity.StudentAnswer;

public interface StudentAnswerRepository extends JpaRepository<StudentAnswer, Integer> {

    // Get all answers submitted in a particular exam attempt
    List<StudentAnswer> findByExamAttemptAttemptId(Integer attemptId);

    // Get a particular answer for a specific exam attempt
    Optional<StudentAnswer> findByExamAttemptAttemptIdAndQuestionId(
            Integer attemptId, Integer questionId);

    // Check whether an answer already exists for a question in an attempt
    boolean existsByExamAttemptAttemptIdAndQuestionId(
            Integer attemptId, Integer questionId);

    // Get all answers for a particular question
    List<StudentAnswer> findByQuestionId(Integer questionId);

    // Get answers based on correctness
    List<StudentAnswer> findByIsCorrect(Boolean isCorrect);

    // Delete all answers belonging to a particular attempt
    void deleteByExamAttemptAttemptId(Integer attemptId);
}
