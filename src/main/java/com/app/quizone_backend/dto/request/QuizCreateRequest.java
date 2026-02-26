package com.app.quizone_backend.dto.request;

import java.util.List;

public class QuizCreateRequest {
    private String quizName;
    private String quizDescription;
    private boolean isPublic = true;
    private boolean isMultipleChoice;
    private List<QuestionsRequest> questions;
    private boolean isSuffle;
    private String difficultyLevel;

    public String getQuizName() {
        return quizName;
    }

    public void setQuizName(String quizName) {
        this.quizName = quizName;
    }

    public boolean isPublic() {
        return isPublic;
    }

    public void setPublic(boolean aPublic) {
        isPublic = aPublic;
    }

    public boolean isMultipleChoice() {
        return isMultipleChoice;
    }

    public void setMultipleChoice(boolean multipleChoice) {
        isMultipleChoice = multipleChoice;
    }

    public List<QuestionsRequest> getQuestions() {
        return questions;
    }

    public void setQuestions(List<QuestionsRequest> questions) {
        this.questions = questions;
    }

    public String getQuizDescription() {
        return quizDescription;
    }

    public void setQuizDescription(String quizDescription) {
        this.quizDescription = quizDescription;
    }

    public boolean isSuffle() {
        return isSuffle;
    }

    public void setSuffle(boolean suffle) {
        isSuffle = suffle;
    }

    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(String difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }
}
