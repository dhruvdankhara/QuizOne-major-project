package com.app.quizone_backend.dto.response;

import com.app.quizone_backend.entity.Users;

public class SignupResponse {
    private String userName;
    private boolean verificationRequired;
    private String email;

    public static SignupResponse setSignupResponse(Users user) {
        SignupResponse signupResponse = new SignupResponse();
        signupResponse.setUserName(user.getUserName());
        signupResponse.setVerificationRequired(true);
        signupResponse.setEmail(user.getEmail());
        return signupResponse;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public boolean isVerificationRequired() {
        return verificationRequired;
    }

    public void setVerificationRequired(boolean verificationRequired) {
        this.verificationRequired = verificationRequired;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
