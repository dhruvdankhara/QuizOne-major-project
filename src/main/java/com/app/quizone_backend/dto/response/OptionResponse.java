package com.app.quizone_backend.dto.response;

import com.app.quizone_backend.entity.Option;

import java.util.ArrayList;
import java.util.List;

public class OptionResponse {
    private String optionId;
    private String option;

    public static List<OptionResponse> setOptionResponse(List<Option> options){
        List<OptionResponse> optionResponses = new ArrayList<>();

        for (Option option : options){
            OptionResponse optionResponse = new OptionResponse();
            optionResponse.setOptionId(option.getId());
            optionResponse.setOption(option.getOptionText());

            optionResponses.add(optionResponse);
        }

        return optionResponses;
    }

    public String getOptionId() {
        return optionId;
    }

    public void setOptionId(String optionId) {
        this.optionId = optionId;
    }

    public String getOption() {
        return option;
    }

    public void setOption(String option) {
        this.option = option;
    }
}
