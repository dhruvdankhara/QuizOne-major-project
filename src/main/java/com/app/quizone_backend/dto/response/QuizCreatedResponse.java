package com.app.quizone_backend.dto.response;

import com.app.quizone_backend.entity.Option;
import com.app.quizone_backend.entity.Question;
import com.app.quizone_backend.entity.Quiz;
import com.app.quizone_backend.entity.Users;

import java.util.ArrayList;
import java.util.List;

public class QuizCreatedResponse {
    private String quizId;
    private boolean isPublic;
    private UserResponse userResponse;
    private List<QuestionsResponse> questions;

    public static QuizCreatedResponse setQuizCreatedResponse(Quiz quiz, Users user){
        QuizCreatedResponse quizCreatedResponse = new QuizCreatedResponse();
        quizCreatedResponse.setQuizId(quiz.getQuizId());
        quizCreatedResponse.setPublic(quiz.isPublic());
        quizCreatedResponse.setQuestions(QuestionsResponse.setQuestionResponse(quiz.getQuestions()));
        quizCreatedResponse.setUserResponse(UserResponse.setUserResponse(user));
        return quizCreatedResponse;
    }

    public String getQuizId() {
        return quizId;
    }

    public void setQuizId(String quizId) {
        this.quizId = quizId;
    }

    public boolean isPublic() {
        return isPublic;
    }

    public void setPublic(boolean aPublic) {
        isPublic = aPublic;
    }

    public UserResponse getUserResponse() {
        return userResponse;
    }

    public void setUserResponse(UserResponse userResponse) {
        this.userResponse = userResponse;
    }

    public List<QuestionsResponse> getQuestions() {
        return questions;
    }

    public void setQuestions(List<QuestionsResponse> questions) {
        this.questions = questions;
    }
}
