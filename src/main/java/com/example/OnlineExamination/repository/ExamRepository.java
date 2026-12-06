
package com.example.OnlineExamination.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.OnlineExamination.entity.Exam;

public interface ExamRepository extends JpaRepository<Exam, Integer> {

    // Find exams using their title
    List<Exam> findByExamTitle(String examTitle);

    // Find exams based on subject
    List<Exam> findBySubject(String subject);

    // Find exams based on status
    List<Exam> findByStatus(String status);

    // Find exams based on title and subject
    List<Exam> findByExamTitleAndSubject(String examTitle, String subject);

    // Check whether an exam exists with the given title
    boolean existsByExamTitle(String examTitle);
}
