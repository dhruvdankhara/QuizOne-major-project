package com.app.quizone_backend.enums.message;

public enum SuccessMessageEnum {
    USER_SIGNUP_SUCCESSFULLY("User signup successfully!"),
    USER_LOGIN_SUCCESSFULLY("User login successfully!"),
    OTP_VERIFICATION_SUCCESSFULLY("OTP verification successfully!"),
    TOKEN_REFRESH_SUCCESSFULLY("Token refresh successfully!"),
    QUIZ_CREATED_SUCCSEFULLY("Quiz created successfully!");

    private String value;

    SuccessMessageEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}