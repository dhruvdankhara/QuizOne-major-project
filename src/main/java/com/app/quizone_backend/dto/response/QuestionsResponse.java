package com.app.quizone_backend.dto.response;

import com.app.quizone_backend.entity.Option;
import com.app.quizone_backend.entity.Question;

import java.util.ArrayList;
import java.util.List;

public class QuestionsResponse {
    private String questionId;
    private String question;
    private List<OptionResponse> options;

    public static List<QuestionsResponse> setQuestionResponse(List<Question> questions) {
        List<QuestionsResponse> questionsResponseList = new ArrayList<>();
        for (Question question : questions){
            QuestionsResponse questionsResponse = new QuestionsResponse();
            questionsResponse.setQuestionId(question.getQuestionId());
            questionsResponse.setQuestion(question.getQuestionText());
            questionsResponse.setOptions(OptionResponse.setOptionResponse(question.getOptions()));
            questionsResponseList.add(questionsResponse);
        }

        return questionsResponseList;
    }

    public String getQuestionId() {
        return questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<OptionResponse> getOptions() {
        return options;
    }

    public void setOptions(List<OptionResponse> options) {
        this.options = options;
    }
}
