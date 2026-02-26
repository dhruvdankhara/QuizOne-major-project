package com.app.quizone_backend.exception;

public class NotFoundException extends BaseException {
    private static final long serialVersionUID = 1L;

    public NotFoundException(NotFound notFound) {
        super(404, notFound.getStatusCode(), notFound.getErrorMessage(), notFound.getDeveloperMessage());
    }

    public enum NotFound{
        USER_NOT_FOUND("404", "User not found!", "User not found!"),
        OTP_NOT_FOUND("404", "OTP not found!", "OTP not found!"),
        TOKEN_NOT_FOUND("404", "Token not found!", "Token not found!"),
        PERMISSION_NOT_FOUND("404", "Permission not found!", "Permission not found!"),
        ROLE_NOT_FOUND("404", "Role not found!", "Role not found!"),
        OTP_NOTFOUND("404", "OTP not found!", "OTP not found!"),
        REFRESH_TOKEN_NOT_FOUND("404", "Refresh token not found!", "Refresh token not found!"),
        USER_HAS_NO_ANY_ROLE("404", "User has no any role!", "User has no any role!"),;

        private String statusCode;
        private String errorMessage;
        private String developerMessage;

        NotFound(String statusCode, String errorMessage, String developerMessage) {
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
