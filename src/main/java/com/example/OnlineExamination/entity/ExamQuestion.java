
package com.example.OnlineExamination.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "exam_question",
    uniqueConstraints = {
        @UniqueConstraint(
            columnNames = {"exam_id", "question_id"}
        )
    }
)
public class ExamQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer examQuestionId;

    @ManyToOne
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;

    @ManyToOne
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    @Column(nullable = false)
    private Integer marks;

    // Default Constructor
    public ExamQuestion() {
    }

    // Getters and Setters

    public Integer getExamQuestionId() {
        return examQuestionId;
    }

    public void setExamQuestionId(Integer examQuestionId) {
        this.examQuestionId = examQuestionId;
    }

    public Exam getExam() {
        return exam;
    }

    public void setExam(Exam exam) {
        this.exam = exam;
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public Integer getMarks() {
        return marks;
    }

    public void setMarks(Integer marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "ExamQuestion [examQuestionId=" + examQuestionId
                + ", exam=" + exam
                + ", question=" + question
                + ", marks=" + marks + "]";
    }
}
