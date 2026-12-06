
package com.example.OnlineExamination.dto;

public class AnswerRequest {

    private Integer attemptId;

    private Integer questionId;

    private String selectedOption;

    // Default Constructor
    public AnswerRequest() {
    }

    // Parameterized Constructor
    public AnswerRequest(Integer attemptId, Integer questionId, String selectedOption) {
        this.attemptId = attemptId;
        this.questionId = questionId;
        this.selectedOption = selectedOption;
    }

    // Getters and Setters

    public Integer getAttemptId() {
        return attemptId;
    }

    public void setAttemptId(Integer attemptId) {
        this.attemptId = attemptId;
    }

    public Integer getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Integer questionId) {
        this.questionId = questionId;
    }

    public String getSelectedOption() {
        return selectedOption;
    }

    public void setSelectedOption(String selectedOption) {
        this.selectedOption = selectedOption;
    }

    @Override
    public String toString() {
        return "AnswerRequest [attemptId=" + attemptId
                + ", questionId=" + questionId
                + ", selectedOption=" + selectedOption + "]";
    }
}
