
package com.example.OnlineExamination.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "student_answer",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"attempt_id", "question_id"}
        )
    }
)
public class StudentAnswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer studentAnswerId;

    @ManyToOne
    @JoinColumn(name = "attempt_id", nullable = false)
    private ExamAttempt examAttempt;

    @ManyToOne
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    @Column(length = 1)
    private String selectedOption;

    @Column(nullable = false)
    private Boolean isCorrect = false;

    @Column(nullable = false)
    private Integer marksAwarded = 0;

    // Default Constructor
    public StudentAnswer() {
    }

    // Getters and Setters

    public Integer getStudentAnswerId() {
        return studentAnswerId;
    }

    public void setStudentAnswerId(Integer studentAnswerId) {
        this.studentAnswerId = studentAnswerId;
    }

    public ExamAttempt getExamAttempt() {
        return examAttempt;
    }

    public void setExamAttempt(ExamAttempt examAttempt) {
        this.examAttempt = examAttempt;
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public String getSelectedOption() {
        return selectedOption;
    }

    public void setSelectedOption(String selectedOption) {
        this.selectedOption = selectedOption;
    }

    public Boolean getIsCorrect() {
        return isCorrect;
    }

    public void setIsCorrect(Boolean isCorrect) {
        this.isCorrect = isCorrect;
    }

    public Integer getMarksAwarded() {
        return marksAwarded;
    }

    public void setMarksAwarded(Integer marksAwarded) {
        this.marksAwarded = marksAwarded;
    }

    @Override
    public String toString() {
        return "StudentAnswer [studentAnswerId=" + studentAnswerId
                + ", selectedOption=" + selectedOption
                + ", isCorrect=" + isCorrect
                + ", marksAwarded=" + marksAwarded + "]";
    }
}
