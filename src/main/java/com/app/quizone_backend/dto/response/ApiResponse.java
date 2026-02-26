package com.app.quizone_backend.dto.response;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.HandlerMapping;

import java.time.LocalDateTime;

public class ApiResponse {
    private String id;
    private String message;
    private String code;
    private String result;
    private Object data;
    private String path;
    private LocalDateTime timeStamp;
    private HttpStatus httpStatus;

    public ApiResponse() {
    }

    public ApiResponse(String code, String message, Object data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }


    public ApiResponse(String id, String message, String code, String result, Object data, String path, LocalDateTime timeStamp) {
        this.id = id;
        this.message = message;
        this.code = code;
        this.result = result;
        this.data = data;
        this.path = path;
        this.timeStamp = timeStamp != null ? timeStamp : LocalDateTime.now();
    }

    public ApiResponse(String code, String message, Object data, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.data = data;
        this.timeStamp = LocalDateTime.now();
        this.httpStatus = httpStatus;
    }


    // Getters and Setters (unchanged as requested)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public static ResponseEntity<Object> setResponse(String message, Object data, HttpStatus httpStatus,
                                                     HttpServletRequest httpServletRequest) {

        ApiResponse response = new ApiResponse(
                String.valueOf(httpStatus.value()),
                message,
                data,
                httpStatus
        );

        Object pathAttr = httpServletRequest.getAttribute(HandlerMapping.PATH_WITHIN_HANDLER_MAPPING_ATTRIBUTE);
        if (pathAttr != null) {
            response.setPath(pathAttr.toString());
        }

        return new ResponseEntity<>(response, httpStatus);
    }
}
