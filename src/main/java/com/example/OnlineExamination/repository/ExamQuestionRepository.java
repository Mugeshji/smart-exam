
package com.example.OnlineExamination.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.OnlineExamination.entity.ExamQuestion;

public interface ExamQuestionRepository extends JpaRepository<ExamQuestion, Integer> {

    // Get all questions assigned to a particular exam
    List<ExamQuestion> findByExamExamId(Integer examId);

    // Get all exams in which a particular question is included
    List<ExamQuestion> findByQuestionId(Integer questionId);

    // Find a particular question assigned to a particular exam
    Optional<ExamQuestion> findByExamExamIdAndQuestionId(
            Integer examId, Integer questionId);

    // Check whether a question is already assigned to an exam
    boolean existsByExamExamIdAndQuestionId(
            Integer examId, Integer questionId);

    // Delete a question from a particular exam
    void deleteByExamExamIdAndQuestionId(
            Integer examId, Integer questionId);
}
