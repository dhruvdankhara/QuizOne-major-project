package com.app.quizone_backend.exception;

public class UnauthorizedException extends BaseException {
    private static final long serialVersionUID = 1L;

    public UnauthorizedException(Unauthorized unauthorized) {
        super(401, unauthorized.getStatusCode(), unauthorized.getErrorMessage(), unauthorized.getDeveloperMessage());
    }

    public UnauthorizedException(String errorMessage, Unauthorized unauthorized) {
        super(401, unauthorized.getStatusCode(), errorMessage, unauthorized.getDeveloperMessage());
    }

    public enum Unauthorized {
        EMAIL_NOT_VERIFIED("401", "Email not verified", "Email not verified"),
        PASSWORD_INCORRECT("401", "Password is incorrect", "Password is incorrect"),
        TOKEN_EXPIRED("401", "Token has expired", "Token has expired"),
        USER_INVALID("401", "User is invalid", "User is invalid"),
        USER_HAS_NO_REQUIRED_ROLE("401", "User does not have the required role", "User does not have the required role");

        private String statusCode;
        private String errorMessage;
        private String developerMessage;

        Unauthorized(String statusCode, String errorMessage, String developerMessage) {
            this.statusCode = statusCode;
            this.errorMessage = errorMessage;
            this.developerMessage = developerMessage;
        }

        public String getStatusCode() {
            return statusCode;
        }

        public String getErrorMessage() {
            return errorMessage;
        }

        public void setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
        }

        public String getDeveloperMessage() {
            return developerMessage;
        }

        public void setDeveloperMessage(String developerMessage) {
            this.developerMessage = developerMessage;
        }
    }
}
