package com.app.quizone_backend.exception;

public class BadRequestException extends BaseException {
    private static final long serialVersionUID = 1L;

    public BadRequestException(BadRequest badRequest) {
        super(400, badRequest.getStatusCode(), badRequest.getErrorMessage(), badRequest.getDeveloperMessage());
    }

    public enum BadRequest {
        NAME_IS_REQUIRED("400", "Name is required!", "Name is required!"),
        PASSWORD_IS_REQUIRED("400", "Password is required!", "Password is required!"),
        EMAIL_IS_REQUIRED("400", "Email is required!", "Email is required!"),
        NUMBER_IS_REQUIRED("400", "Number is required!", "Number is required!"),
        OTP_IS_REQUIRED("400", "OTP is required!", "OTP is required!"),
        OTP_IS_EXPIRED("400", "OTP is expired!", "OTP is expired!"),
        OTP_IS_INVALID("400", "OTP is invalid!", "OTP is invalid!"),
        OPTION_IS_REQUIRED("400", "Each question must have at least 2 option",
                "Each question must have at least 2 option"),
        CORRECT_OPTION_IS_REQUIRED("400", "Each question must have at least 1 correct option",
                "Each question must have at least 1 correct option"),
        MULTIPLE_CORRECT_OPTIONS_NOT_ALLOWED("400",
                "Multiple correct options are not allowed for non-multiple choice quizzes",
                "Multiple correct options are not allowed for non-multiple choice quizzes"),
        QUESTION_IS_REQUIRED("400", "At least one question is required!", "At least one question is required!"),
        QUESTION_TEXT_IS_REQUIRED("400", "Question text is required!", "Question text is required!"),
        OPTION_TEXT_IS_REQUIRED("400", "Option text is required!", "Option text is required!");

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
