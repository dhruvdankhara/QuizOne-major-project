package com.app.quizone_backend.exception;

public class BadRequestException extends BaseException {
    private static final long serialVersionUID = 1L;

    public BadRequestException(BadRequest badRequest) {
        super(400, badRequest.getStatusCode(), badRequest.getErrorMessage(), badRequest.getDeveloperMessage());
    }

    public enum BadRequest{
        NAME_IS_REQUIRED("400", "Name is required!", "Name is required!"),
        PASSWORD_IS_REQUIRED("400", "Password is required!", "Password is required!"),
        EMAIL_IS_REQUIRED("400", "Email is required!", "Email is required!"),
        NUMBER_IS_REQUIRED("400", "Number is required!", "Number is required!"),
        OTP_IS_REQUIRED("400", "OTP is required!", "OTP is required!"),
        OTP_IS_EXPIRED("400", "OTP is expired!", "OTP is expired!"),
        OTP_IS_INVALID("400", "OTP is invalid!", "OTP is invalid!"),;

        private String statusCode;
        private String errorMessage;
        private String developerMessage;

        BadRequest(String statusCode, String errorMessage, String developerMessage) {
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
