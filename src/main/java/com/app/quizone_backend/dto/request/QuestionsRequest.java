package com.app.quizone_backend.dto.request;

import com.app.quizone_backend.entity.Option;

import java.util.List;

public class QuestionsRequest {
    private String question;
    private List<OptionsRequest> options;

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public List<OptionsRequest> getOptions() {
        return options;
    }

    public void setOptions(List<OptionsRequest> options) {
        this.options = options;
    }
}
