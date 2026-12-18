
package com.example.OnlineExamination.service;

import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.example.OnlineExamination.dto.ExamRequest;
import com.example.OnlineExamination.dto.ExamResponse;
import com.example.OnlineExamination.entity.Exam;
import com.example.OnlineExamination.repository.ExamRepository;

@Service
public class ExamService {

    private final ExamRepository examRepository;

    public ExamService(ExamRepository examRepository) {
        this.examRepository = examRepository;
    }

    // 1. Add Exam
    @CacheEvict(value = {
        "allExams", "examById", "examsByTitle",
        "examsBySubject", "examsByStatus"
    }, allEntries = true)
    public ExamResponse addExam(ExamRequest request) {

        validateExamRequest(request);

        if (examRepository.existsByExamTitle(request.getExamTitle())) {
            throw new RuntimeException("Exam title already exists");
        }

        Exam exam = new Exam();

        exam.setExamTitle(request.getExamTitle());
        exam.setSubject(request.getSubject());
        exam.setDuration(request.getDuration());
        exam.setTotalMarks(request.getTotalMarks());
        exam.setStartTime(request.getStartTime());
        exam.setEndTime(request.getEndTime());
        exam.setStatus(request.getStatus());

        Exam savedExam = examRepository.save(exam);

        return convertToResponse(savedExam);
    }

    // 2. Get All Exams
    @Cacheable(value = "allExams")
    public List<ExamResponse> getAllExams() {

        System.out.println("Fetching all exams from PostgreSQL");

        return examRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // 3. Get Exam By ID
    @Cacheable(value = "examById", key = "#examId")
    public ExamResponse getExamById(Integer examId) {

        System.out.println("Fetching exam from PostgreSQL: " + examId);

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        return convertToResponse(exam);
    }

    // 4. Get Exams By Title
    @Cacheable(value = "examsByTitle", key = "#examTitle")
    public List<ExamResponse> getExamsByTitle(String examTitle) {

        return examRepository.findByExamTitle(examTitle)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // 5. Get Exams By Subject
    @Cacheable(value = "examsBySubject", key = "#subject")
    public List<ExamResponse> getExamsBySubject(String subject) {

        return examRepository.findBySubject(subject)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // 6. Get Exams By Status
    @Cacheable(value = "examsByStatus", key = "#status")
    public List<ExamResponse> getExamsByStatus(String status) {

        return examRepository.findByStatus(status)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // 7. Update Exam
    @CacheEvict(value = {
        "allExams", "examById", "examsByTitle",
        "examsBySubject", "examsByStatus"
    }, allEntries = true)
    public ExamResponse updateExam(Integer examId, ExamRequest request) {

        validateExamRequest(request);

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        if (!exam.getExamTitle().equals(request.getExamTitle())
                && examRepository.existsByExamTitle(request.getExamTitle())) {

            throw new RuntimeException("Exam title already exists");
        }

        exam.setExamTitle(request.getExamTitle());
        exam.setSubject(request.getSubject());
        exam.setDuration(request.getDuration());
        exam.setTotalMarks(request.getTotalMarks());
        exam.setStartTime(request.getStartTime());
        exam.setEndTime(request.getEndTime());
        exam.setStatus(request.getStatus());

        Exam updatedExam = examRepository.save(exam);

        return convertToResponse(updatedExam);
    }

    // 8. Delete Exam
    @CacheEvict(value = {
        "allExams", "examById", "examsByTitle",
        "examsBySubject", "examsByStatus"
    }, allEntries = true)
    public void deleteExam(Integer examId) {

        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new RuntimeException("Exam not found"));

        examRepository.delete(exam);
    }

    // 9. Check Whether Exam Exists
    public boolean examExists(Integer examId) {

        return examRepository.existsById(examId);
    }

    // 10. Convert Entity Into DTO
    private ExamResponse convertToResponse(Exam exam) {

        return new ExamResponse(
                exam.getExamId(),
                exam.getExamTitle(),
                exam.getSubject(),
                exam.getDuration(),
                exam.getTotalMarks(),
                exam.getStartTime(),
                exam.getEndTime(),
                exam.getStatus()
        );
    }

    // 11. Validate Exam Details
    private void validateExamRequest(ExamRequest request) {

        if (request == null) {
            throw new RuntimeException("Exam details cannot be empty");
        }

        if (request.getExamTitle() == null
                || request.getExamTitle().isBlank()) {
            throw new RuntimeException("Exam title is required");
        }

        if (request.getSubject() == null
                || request.getSubject().isBlank()) {
            throw new RuntimeException("Subject is required");
        }

        if (request.getDuration() == null || request.getDuration() <= 0) {
            throw new RuntimeException("Duration must be greater than zero");
        }

        if (request.getTotalMarks() == null || request.getTotalMarks() <= 0) {
            throw new RuntimeException("Total marks must be greater than zero");
        }

        if (request.getStartTime() != null
                && request.getEndTime() != null
                && !request.getEndTime().isAfter(request.getStartTime())) {
            throw new RuntimeException("End time must be after start time");
        }

        if (request.getStatus() == null || request.getStatus().isBlank()) {
            throw new RuntimeException("Exam status is required");
        }
    }
}
