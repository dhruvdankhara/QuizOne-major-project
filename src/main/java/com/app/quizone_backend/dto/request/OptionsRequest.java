package com.app.quizone_backend.dto.request;

public class OptionsRequest {
    private String option;
    private boolean isCorrect;

    public String getOption() {
        return option;
    }

    public void setOption(String option) {
        this.option = option;
    }

    public boolean isCorrect() {
        return isCorrect;
    }

    public void setCorrect(boolean correct) {
        isCorrect = correct;
    }
}
