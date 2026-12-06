
package com.example.OnlineExamination.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.OnlineExamination.entity.ExamAttempt;

public interface ExamAttemptRepository extends JpaRepository<ExamAttempt, Integer> {

    // Get all exam attempts made by a particular student
    List<ExamAttempt> findByStudentUserId(Integer userId);

    // Get all attempts for a particular exam
    List<ExamAttempt> findByExamExamId(Integer examId);

    // Get a particular student's attempt for a particular exam
    Optional<ExamAttempt> findByStudentUserIdAndExamExamId(
            Integer userId, Integer examId);

    // Check whether a student has already attempted an exam
    boolean existsByStudentUserIdAndExamExamId(
            Integer userId, Integer examId);

    // Get attempts based on status
    List<ExamAttempt> findByStatus(String status);
}
