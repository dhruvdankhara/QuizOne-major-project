package com.app.quizone_backend.exception;

public class DuplicateEntryException extends BaseException {
    private  static final long serialVersionUID = 1L;

    public DuplicateEntryException(DuplicateEntry conflict){
        super(409, conflict.getStatusCode(), conflict.getErrorMessage(), conflict.getDeveloperMessage());
    }

    public enum DuplicateEntry {
        USERNAME_ALREADY_EXISTS("409", "Username already exists!.", "Username already exists!"),
        EMAIL_ALREADY_EXISTS("409", "Email already exists!", "Email already exists!"),;

        DuplicateEntry(String statusCode, String errorMessage, String developerMessage) {
            this.statusCode = statusCode;
            this.errorMessage = errorMessage;
            this.developerMessage = developerMessage;
        }

        private String statusCode;
        private String errorMessage;
        private String developerMessage;

        public String getStatusCode() {
            return statusCode;
        }

        public void setStatusCode(String statusCode) {
            this.statusCode = statusCode;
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
